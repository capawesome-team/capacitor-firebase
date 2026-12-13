import { WebPlugin } from '@capacitor/core';
import { getApp } from 'firebase/app';
import type {
  QueryCompositeFilterConstraint as FirebaseQueryCompositeFilterConstraint,
  QueryConstraint as FirebaseQueryConstraint,
  QueryFieldFilterConstraint as FirebaseQueryFieldFilterConstraint,
  QueryFilterConstraint as FirebaseQueryFilterConstraint,
  QueryNonFilterConstraint as FirebaseQueryNonFilterConstraint,
  Firestore,
  Query,
  Unsubscribe,
} from 'firebase/firestore';
import {
  Bytes as FirebaseBytes,
  CACHE_SIZE_UNLIMITED,
  DocumentReference as FirebaseDocumentReference,
  GeoPoint as FirebaseGeoPoint,
  Timestamp as FirebaseTimestamp,
  addDoc,
  and,
  arrayRemove,
  arrayUnion,
  clearIndexedDbPersistence,
  collection,
  collectionGroup,
  connectFirestoreEmulator,
  deleteDoc,
  deleteField,
  disableNetwork,
  doc,
  enableNetwork,
  endAt,
  endBefore,
  getCountFromServer,
  getDoc,
  getDocs,
  getFirestore,
  increment,
  initializeFirestore,
  limit,
  limitToLast,
  memoryLocalCache,
  onSnapshot,
  or,
  orderBy,
  persistentLocalCache,
  persistentMultipleTabManager,
  persistentSingleTabManager,
  query,
  serverTimestamp,
  setDoc,
  startAfter,
  startAt,
  terminate,
  updateDoc,
  where,
  writeBatch,
} from 'firebase/firestore';

import { Bytes } from './bytes';
import type {
  AddCollectionGroupSnapshotListenerCallback,
  AddCollectionGroupSnapshotListenerOptions,
  AddCollectionSnapshotListenerCallback,
  AddCollectionSnapshotListenerCallbackEvent,
  AddCollectionSnapshotListenerOptions,
  AddDocumentOptions,
  AddDocumentResult,
  AddDocumentSnapshotListenerCallback,
  AddDocumentSnapshotListenerCallbackEvent,
  AddDocumentSnapshotListenerOptions,
  ClearPersistenceOptions,
  DeleteDocumentOptions,
  DisableNetworkOptions,
  DisablePersistenceOptions,
  DocumentData,
  EnableNetworkOptions,
  EnablePersistenceOptions,
  FirebaseFirestorePlugin,
  GetCollectionGroupOptions,
  GetCollectionGroupResult,
  GetCollectionOptions,
  GetCollectionResult,
  GetCountFromServerOptions,
  GetCountFromServerResult,
  GetDocumentOptions,
  GetDocumentResult,
  QueryCompositeFilterConstraint,
  QueryConstraint,
  QueryFieldFilterConstraint,
  QueryFilterConstraint,
  QueryNonFilterConstraint,
  RemoveSnapshotListenerOptions,
  SetDocumentOptions,
  TerminateOptions,
  UpdateDocumentOptions,
  UseEmulatorOptions,
  WriteBatchOptions,
} from './definitions';
import { DocumentReference } from './document-reference';
import { FieldValue } from './field-value';
import { GeoPoint } from './geopoint';
import {
  deserializeSpecialNumber,
  serializeSpecialNumber,
} from './special-number';
import { Timestamp } from './timestamp';

type ServerTimestamps = 'estimate' | 'previous' | 'none';

function normalizeServerTimestamps(value: unknown): ServerTimestamps {
  return value === 'estimate' || value === 'previous' ? value : 'none';
}

export class FirebaseFirestoreWeb
  extends WebPlugin
  implements FirebaseFirestorePlugin
{
  private static errorCacheSizeBytesInvalid =
    'cacheSizeBytes must be -1 or at least 1048576.';
  private static errorLimitInvalid = 'limit is invalid.';
  /** The server takes no query limit above this value. */
  private static maximumQueryLimit = 2147483647;
  private static minimumCacheSizeBytes = 1048576;

  private readonly unsubscribesMap: Map<string, Unsubscribe> = new Map();
  private lastListenerId = 0;

  public async addCollectionGroupSnapshotListener<
    T extends DocumentData = DocumentData,
  >(
    options: AddCollectionGroupSnapshotListenerOptions,
    callback: AddCollectionGroupSnapshotListenerCallback<T>,
  ): Promise<string> {
    const collectionQuery = await this.buildCollectionQuery(
      options,
      'collectionGroup',
    );
    const unsubscribe = onSnapshot(
      collectionQuery,
      {
        includeMetadataChanges: options.includeMetadataChanges,
        source: options.source,
      },
      snapshot => {
        const event: AddCollectionSnapshotListenerCallbackEvent<T> = {
          snapshots: snapshot.docs.map(documentSnapshot => ({
            id: documentSnapshot.id,
            path: documentSnapshot.ref.path,
            data: this.deserializeData(
              documentSnapshot.data({
                serverTimestamps: normalizeServerTimestamps(
                  options.serverTimestamps,
                ),
              }),
            ) as T,
            metadata: {
              hasPendingWrites: documentSnapshot.metadata.hasPendingWrites,
              fromCache: documentSnapshot.metadata.fromCache,
            },
          })),
        };
        callback(event, undefined);
      },
      error => callback(null, error),
    );
    const id = this.generateListenerId();
    this.unsubscribesMap.set(id, unsubscribe);
    return id;
  }

  public async addCollectionSnapshotListener<
    T extends DocumentData = DocumentData,
  >(
    options: AddCollectionSnapshotListenerOptions,
    callback: AddCollectionSnapshotListenerCallback<T>,
  ): Promise<string> {
    const collectionQuery = await this.buildCollectionQuery(
      options,
      'collection',
    );
    const unsubscribe = onSnapshot(
      collectionQuery,
      {
        includeMetadataChanges: options.includeMetadataChanges,
        source: options.source,
      },
      snapshot => {
        const event: AddCollectionSnapshotListenerCallbackEvent<T> = {
          snapshots: snapshot.docs.map(documentSnapshot => ({
            id: documentSnapshot.id,
            path: documentSnapshot.ref.path,
            data: this.deserializeData(
              documentSnapshot.data({
                serverTimestamps: normalizeServerTimestamps(
                  options.serverTimestamps,
                ),
              }),
            ) as T,
            metadata: {
              hasPendingWrites: documentSnapshot.metadata.hasPendingWrites,
              fromCache: documentSnapshot.metadata.fromCache,
            },
          })),
        };
        callback(event, undefined);
      },
      error => callback(null, error),
    );
    const id = this.generateListenerId();
    this.unsubscribesMap.set(id, unsubscribe);
    return id;
  }

  public async addDocument(
    options: AddDocumentOptions,
  ): Promise<AddDocumentResult> {
    const firestore = this.getFirestoreInstance(options.appName);
    const { reference, data } = options;
    const documentReference = await addDoc<DocumentData, DocumentData>(
      collection(firestore, reference),
      this.serializeData(firestore, data),
    );
    return {
      reference: DocumentReference.fromPath(documentReference.path),
    };
  }

  public async addDocumentSnapshotListener<
    T extends DocumentData = DocumentData,
  >(
    options: AddDocumentSnapshotListenerOptions,
    callback: AddDocumentSnapshotListenerCallback<T>,
  ): Promise<string> {
    const firestore = this.getFirestoreInstance(options.appName);
    const unsubscribe = onSnapshot(
      doc(firestore, options.reference),
      {
        includeMetadataChanges: options.includeMetadataChanges,
        source: options.source,
      },
      snapshot => {
        const data = snapshot.data({
          serverTimestamps: normalizeServerTimestamps(options.serverTimestamps),
        });
        const event: AddDocumentSnapshotListenerCallbackEvent<T> = {
          snapshot: {
            id: snapshot.id,
            path: snapshot.ref.path,
            data: (data === undefined
              ? null
              : this.deserializeData(data)) as T | null,
            metadata: {
              hasPendingWrites: snapshot.metadata.hasPendingWrites,
              fromCache: snapshot.metadata.fromCache,
            },
          },
        };
        callback(event, undefined);
      },
      error => callback(null, error),
    );
    const id = this.generateListenerId();
    this.unsubscribesMap.set(id, unsubscribe);
    return id;
  }

  public async clearPersistence(
    options?: ClearPersistenceOptions,
  ): Promise<void> {
    const firestore = this.getFirestoreInstance(options?.appName);
    await clearIndexedDbPersistence(firestore);
  }

  public async deleteDocument(options: DeleteDocumentOptions): Promise<void> {
    const firestore = this.getFirestoreInstance(options.appName);
    const { reference } = options;
    await deleteDoc(doc(firestore, reference));
  }

  public async disableNetwork(options?: DisableNetworkOptions): Promise<void> {
    const firestore = this.getFirestoreInstance(options?.appName);
    await disableNetwork(firestore);
  }

  public async disablePersistence(
    options?: DisablePersistenceOptions,
  ): Promise<void> {
    initializeFirestore(getApp(options?.appName), {
      localCache: memoryLocalCache(),
    });
  }

  public async enableNetwork(options?: EnableNetworkOptions): Promise<void> {
    const firestore = this.getFirestoreInstance(options?.appName);
    await enableNetwork(firestore);
  }

  public async enablePersistence(
    options?: EnablePersistenceOptions,
  ): Promise<void> {
    const cacheSizeBytes = Number.isInteger(options?.cacheSizeBytes)
      ? options?.cacheSizeBytes
      : undefined;
    if (
      cacheSizeBytes !== undefined &&
      cacheSizeBytes !== CACHE_SIZE_UNLIMITED &&
      cacheSizeBytes < FirebaseFirestoreWeb.minimumCacheSizeBytes
    ) {
      throw new Error(FirebaseFirestoreWeb.errorCacheSizeBytesInvalid);
    }
    const tabManager = options?.synchronizeTabs
      ? persistentMultipleTabManager()
      : persistentSingleTabManager(undefined);
    initializeFirestore(getApp(options?.appName), {
      localCache: persistentLocalCache({ tabManager, cacheSizeBytes }),
    });
  }

  public async getCollection<T extends DocumentData>(
    options: GetCollectionOptions,
  ): Promise<GetCollectionResult<T>> {
    const collectionQuery = await this.buildCollectionQuery(
      options,
      'collection',
    );
    const collectionSnapshot = await getDocs(collectionQuery);
    return {
      snapshots: collectionSnapshot.docs.map(documentSnapshot => ({
        id: documentSnapshot.id,
        path: documentSnapshot.ref.path,
        data: this.deserializeData(documentSnapshot.data()) as T,
        metadata: {
          hasPendingWrites: documentSnapshot.metadata.hasPendingWrites,
          fromCache: documentSnapshot.metadata.fromCache,
        },
      })),
    };
  }

  public async getCollectionGroup<T extends DocumentData>(
    options: GetCollectionGroupOptions,
  ): Promise<GetCollectionGroupResult<T>> {
    const collectionQuery = await this.buildCollectionQuery(
      options,
      'collectionGroup',
    );
    const collectionSnapshot = await getDocs(collectionQuery);
    return {
      snapshots: collectionSnapshot.docs.map(documentSnapshot => ({
        id: documentSnapshot.id,
        path: documentSnapshot.ref.path,
        data: this.deserializeData(documentSnapshot.data()) as T,
        metadata: {
          hasPendingWrites: documentSnapshot.metadata.hasPendingWrites,
          fromCache: documentSnapshot.metadata.fromCache,
        },
      })),
    };
  }

  public async getCountFromServer(
    options: GetCountFromServerOptions,
  ): Promise<GetCountFromServerResult> {
    const collectionQuery = await this.buildCollectionQuery(
      options,
      'collection',
    );
    const snapshot = await getCountFromServer(collectionQuery);
    return { count: snapshot.data().count };
  }

  public async getDocument<T extends DocumentData>(
    options: GetDocumentOptions,
  ): Promise<GetDocumentResult<T>> {
    const firestore = this.getFirestoreInstance(options.appName);
    const { reference } = options;
    const documentSnapshot = await getDoc(doc(firestore, reference));
    const documentSnapshotData = documentSnapshot.data();
    return {
      snapshot: {
        id: documentSnapshot.id,
        path: documentSnapshot.ref.path,
        data: (documentSnapshotData === undefined
          ? null
          : this.deserializeData(documentSnapshotData)) as T | null,
        metadata: {
          hasPendingWrites: documentSnapshot.metadata.hasPendingWrites,
          fromCache: documentSnapshot.metadata.fromCache,
        },
      },
    };
  }

  public async removeAllListeners(): Promise<void> {
    this.unsubscribesMap.forEach(unsubscribe => unsubscribe());
    this.unsubscribesMap.clear();
    await super.removeAllListeners();
  }

  public async removeSnapshotListener(
    options: RemoveSnapshotListenerOptions,
  ): Promise<void> {
    const unsubscribe = this.unsubscribesMap.get(options.callbackId);

    if (!unsubscribe) {
      return;
    }

    unsubscribe();
    this.unsubscribesMap.delete(options.callbackId);
  }

  public async setDocument(options: SetDocumentOptions): Promise<void> {
    const firestore = this.getFirestoreInstance(options.appName);
    const { reference, data, merge } = options;
    await setDoc<DocumentData, DocumentData>(
      doc(firestore, reference),
      this.serializeData(firestore, data),
      {
        merge,
      },
    );
  }

  public async terminate(options?: TerminateOptions): Promise<void> {
    const firestore = this.getFirestoreInstance(options?.appName);
    await terminate(firestore);
  }

  public async updateDocument(options: UpdateDocumentOptions): Promise<void> {
    const firestore = this.getFirestoreInstance(options.appName);
    const { reference, data } = options;
    await updateDoc<DocumentData, DocumentData>(
      doc(firestore, reference),
      this.serializeData(firestore, data),
    );
  }

  public async useEmulator(options: UseEmulatorOptions): Promise<void> {
    const firestore = this.getFirestoreInstance(options.appName);
    const port = options.port || 8080;
    connectFirestoreEmulator(firestore, options.host, port);
  }

  public async writeBatch(options: WriteBatchOptions): Promise<void> {
    const firestore = this.getFirestoreInstance(options.appName);
    const { operations } = options;
    const batch = writeBatch(firestore);
    for (const operation of operations) {
      const { type, reference, data, options } = operation;
      const documentReference = doc(firestore, reference);
      switch (type) {
        case 'set':
          batch.set(
            documentReference,
            this.serializeData(firestore, data ?? {}),
            options ?? {},
          );
          break;
        case 'update':
          batch.update(
            documentReference,
            this.serializeData(firestore, data ?? {}),
          );
          break;
        case 'delete':
          batch.delete(documentReference);
          break;
      }
    }
    await batch.commit();
  }

  private async buildCollectionQuery(
    options:
      | GetCollectionOptions
      | GetCollectionGroupOptions
      | GetCountFromServerOptions
      | AddCollectionSnapshotListenerOptions,
    type: 'collection' | 'collectionGroup',
  ): Promise<Query<DocumentData, DocumentData>> {
    const firestore = this.getFirestoreInstance(options.appName);
    let collectionQuery: Query;
    if (options.compositeFilter) {
      const compositeFilter = this.buildFirebaseQueryCompositeFilterConstraint(
        firestore,
        options.compositeFilter,
      );
      const queryConstraints =
        await this.buildFirebaseQueryNonFilterConstraints(
          firestore,
          options.queryConstraints || [],
        );
      collectionQuery = query(
        type === 'collection'
          ? collection(firestore, options.reference)
          : collectionGroup(firestore, options.reference),
        compositeFilter,
        ...queryConstraints,
      );
    } else {
      const queryConstraints = await this.buildFirebaseQueryConstraints(
        firestore,
        options.queryConstraints || [],
      );
      collectionQuery = query(
        type === 'collection'
          ? collection(firestore, options.reference)
          : collectionGroup(firestore, options.reference),
        ...queryConstraints,
      );
    }
    return collectionQuery;
  }

  private buildFirebaseQueryCompositeFilterConstraint(
    firestore: Firestore,
    compositeFilter: QueryCompositeFilterConstraint,
  ): FirebaseQueryCompositeFilterConstraint {
    const queryConstraints = this.buildFirebaseQueryFilterConstraints(
      firestore,
      compositeFilter.queryConstraints,
    );
    if (compositeFilter.type === 'and') {
      return and(...queryConstraints);
    } else {
      return or(...queryConstraints);
    }
  }

  private async buildFirebaseQueryConstraint(
    firestore: Firestore,
    queryConstraint: QueryConstraint,
  ): Promise<FirebaseQueryConstraint> {
    if (queryConstraint.type === 'where') {
      return this.buildFirebaseQueryFieldFilterConstraint(
        firestore,
        queryConstraint,
      );
    } else {
      return await this.buildFirebaseQueryNonFilterConstraint(
        firestore,
        queryConstraint,
      );
    }
  }

  private async buildFirebaseQueryConstraints(
    firestore: Firestore,
    queryConstraints: QueryConstraint[],
  ): Promise<FirebaseQueryConstraint[]> {
    const firebaseQueryConstraints: FirebaseQueryConstraint[] = [];
    for (const queryConstraint of queryConstraints) {
      const firebaseQueryConstraint = await this.buildFirebaseQueryConstraint(
        firestore,
        queryConstraint,
      );
      firebaseQueryConstraints.push(firebaseQueryConstraint);
    }
    return firebaseQueryConstraints;
  }

  private buildFirebaseQueryFieldFilterConstraint(
    firestore: Firestore,
    queryfilterConstraints: QueryFieldFilterConstraint,
  ): FirebaseQueryFieldFilterConstraint {
    return where(
      queryfilterConstraints.fieldPath,
      queryfilterConstraints.opStr,
      this.serializeFilterValue(firestore, queryfilterConstraints.value),
    );
  }

  private buildFirebaseQueryFilterConstraint(
    firestore: Firestore,
    queryFilterConstraints: QueryFilterConstraint,
  ): FirebaseQueryFilterConstraint {
    if (queryFilterConstraints.type === 'where') {
      return this.buildFirebaseQueryFieldFilterConstraint(
        firestore,
        queryFilterConstraints,
      );
    } else {
      return this.buildFirebaseQueryCompositeFilterConstraint(
        firestore,
        queryFilterConstraints,
      );
    }
  }

  private buildFirebaseQueryFilterConstraints(
    firestore: Firestore,
    queryfilterConstraints: QueryFilterConstraint[],
  ): FirebaseQueryFilterConstraint[] {
    const firebaseQueryFilterConstraints: FirebaseQueryFilterConstraint[] = [];
    for (const queryfilterConstraint of queryfilterConstraints) {
      const firebaseQueryFilterConstraint =
        this.buildFirebaseQueryFilterConstraint(
          firestore,
          queryfilterConstraint,
        );
      firebaseQueryFilterConstraints.push(firebaseQueryFilterConstraint);
    }
    return firebaseQueryFilterConstraints;
  }

  private async buildFirebaseQueryNonFilterConstraint(
    firestore: Firestore,
    queryConstraints: QueryNonFilterConstraint,
  ): Promise<FirebaseQueryNonFilterConstraint> {
    switch (queryConstraints.type) {
      case 'orderBy':
        return orderBy(
          queryConstraints.fieldPath,
          queryConstraints.directionStr,
        );
      case 'limit':
      case 'limitToLast': {
        // ALWAYS check only a number here. A missing limit must pass, as before.
        if (
          typeof queryConstraints.limit === 'number' &&
          !Number.isInteger(queryConstraints.limit)
        ) {
          throw new Error(FirebaseFirestoreWeb.errorLimitInvalid);
        }
        // NEVER use Math.min here. It turns a missing limit into NaN.
        const cappedLimit =
          queryConstraints.limit > FirebaseFirestoreWeb.maximumQueryLimit
            ? FirebaseFirestoreWeb.maximumQueryLimit
            : queryConstraints.limit;
        switch (queryConstraints.type) {
          case 'limit':
            return limit(cappedLimit);
          case 'limitToLast':
            return limitToLast(cappedLimit);
        }
      }
      case 'startAt':
      case 'startAfter':
      case 'endAt':
      case 'endBefore': {
        const documentSnapshot = await getDoc(
          doc(firestore, queryConstraints.reference),
        );
        switch (queryConstraints.type) {
          case 'startAt':
            return startAt(documentSnapshot);
          case 'startAfter':
            return startAfter(documentSnapshot);
          case 'endAt':
            return endAt(documentSnapshot);
          case 'endBefore':
            return endBefore(documentSnapshot);
        }
      }
    }
  }

  private async buildFirebaseQueryNonFilterConstraints(
    firestore: Firestore,
    queryConstraints: QueryNonFilterConstraint[],
  ): Promise<FirebaseQueryNonFilterConstraint[]> {
    const firebaseQueryNonFilterConstraints: FirebaseQueryNonFilterConstraint[] =
      [];
    for (const queryConstraint of queryConstraints) {
      const firebaseQueryNonFilterConstraint =
        await this.buildFirebaseQueryNonFilterConstraint(
          firestore,
          queryConstraint,
        );
      firebaseQueryNonFilterConstraints.push(firebaseQueryNonFilterConstraint);
    }
    return firebaseQueryNonFilterConstraints;
  }

  private deserializeData(data: any): any {
    if (data === null || data === undefined) {
      return data;
    }
    if (data instanceof FirebaseTimestamp) {
      return {
        __type__: 'timestamp',
        seconds: data.seconds,
        nanoseconds: data.nanoseconds,
      };
    }
    if (data instanceof FirebaseGeoPoint) {
      return {
        __type__: 'geopoint',
        latitude: data.latitude,
        longitude: data.longitude,
      };
    }
    if (data instanceof FirebaseDocumentReference) {
      return {
        __type__: 'documentReference',
        id: data.id,
        path: data.path,
      };
    }
    if (data instanceof FirebaseBytes) {
      return {
        __type__: 'bytes',
        bytes: data.toBase64(),
      };
    }
    if (typeof data === 'number' && !Number.isFinite(data)) {
      return serializeSpecialNumber(data);
    }
    if (Array.isArray(data)) {
      return data.map(item => this.deserializeData(item));
    }
    if (typeof data === 'object') {
      const result: Record<string, any> = {};
      for (const key of Object.keys(data)) {
        result[key] = this.deserializeData(data[key]);
      }
      return result;
    }
    return data;
  }

  private serializeData(firestore: Firestore, data: any): any {
    if (data instanceof Timestamp) {
      return new FirebaseTimestamp(data.seconds, data.nanoseconds);
    }
    if (data instanceof GeoPoint) {
      return new FirebaseGeoPoint(data.latitude, data.longitude);
    }
    if (data instanceof Bytes) {
      return FirebaseBytes.fromBase64String(data.toBase64());
    }
    if (data instanceof FieldValue) {
      return this.serializeFieldValue(firestore, data.toJSON());
    }
    if (data === null || data === undefined) {
      return data;
    }
    if (Array.isArray(data)) {
      return data.map(item => this.serializeData(firestore, item));
    }
    if (typeof data === 'object') {
      if (data.__type__) {
        return this.serializeMarker(firestore, data);
      }
      const result: Record<string, any> = {};
      for (const key of Object.keys(data)) {
        result[key] = this.serializeData(firestore, data[key]);
      }
      return result;
    }
    return data;
  }

  private serializeFieldValue(firestore: Firestore, marker: any): any {
    return this.serializeMarker(firestore, marker);
  }

  private serializeFilterValue(firestore: Firestore, value: any): any {
    return this.serializeData(firestore, value);
  }

  private serializeMarker(firestore: Firestore, marker: any): any {
    switch (marker.__type__) {
      case 'timestamp':
        return new FirebaseTimestamp(marker.seconds, marker.nanoseconds);
      case 'geopoint':
        return new FirebaseGeoPoint(marker.latitude, marker.longitude);
      case 'documentReference':
        return doc(firestore, marker.path);
      case 'bytes':
        return FirebaseBytes.fromBase64String(marker.bytes);
      case 'number':
        return deserializeSpecialNumber(marker.value);
      case 'serverTimestamp':
        return serverTimestamp();
      case 'arrayUnion':
        return arrayUnion(
          ...(marker.elements || []).map((e: any) =>
            this.serializeData(firestore, e),
          ),
        );
      case 'arrayRemove':
        return arrayRemove(
          ...(marker.elements || []).map((e: any) =>
            this.serializeData(firestore, e),
          ),
        );
      case 'delete':
        return deleteField();
      case 'increment':
        return increment(marker.operand);
      default:
        return marker;
    }
  }

  private generateListenerId(): string {
    return (++this.lastListenerId).toString();
  }

  private getFirestoreInstance(appName?: string): Firestore {
    return getFirestore(getApp(appName));
  }
}
