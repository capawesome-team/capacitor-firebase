/// <reference types="@capacitor/cli" />

import type { DocumentReference } from './document-reference';

declare module '@capacitor/cli' {
  export interface PluginsConfig {
    /**
     * These configuration values are available:
     *
     * @since 8.2.0
     */
    FirebaseFirestore?: {
      /**
       * The database ID of the Firestore database to use.
       *
       * This option applies only to calls without `appName`.
       * A call with `appName` always uses the default database of that app.
       *
       * Only available for Android and iOS.
       *
       * @since 8.2.0
       */
      databaseId?: string;
    };
  }
}

export interface FirebaseFirestorePlugin {
  /**
   * Adds a new document to a collection with the given data.
   *
   * @since 5.2.0
   */
  addDocument(options: AddDocumentOptions): Promise<AddDocumentResult>;
  /**
   * Adds a listener for collection group snapshot events.
   *
   * @since 6.1.0
   */
  addCollectionGroupSnapshotListener<T extends DocumentData = DocumentData>(
    options: AddCollectionGroupSnapshotListenerOptions,
    callback: AddCollectionGroupSnapshotListenerCallback<T>,
  ): Promise<CallbackId>;
  /**
   * Adds a listener for collection snapshot events.
   *
   * @since 5.2.0
   */
  addCollectionSnapshotListener<T extends DocumentData = DocumentData>(
    options: AddCollectionSnapshotListenerOptions,
    callback: AddCollectionSnapshotListenerCallback<T>,
  ): Promise<CallbackId>;
  /**
   * Adds a listener for document snapshot events.
   *
   * @since 5.2.0
   */
  addDocumentSnapshotListener<T extends DocumentData = DocumentData>(
    options: AddDocumentSnapshotListenerOptions,
    callback: AddDocumentSnapshotListenerCallback<T>,
  ): Promise<CallbackId>;
  /**
   * Clears the persistent storage. This includes pending writes and cached documents.
   *
   * **Attention**: The Firestore instance must not be running.
   * Call this method before the first read or write, or after `terminate()`.
   *
   * @since 5.2.0
   */
  clearPersistence(options?: ClearPersistenceOptions): Promise<void>;
  /**
   * Deletes the document referred to by the specified reference.
   *
   * @since 5.2.0
   */
  deleteDocument(options: DeleteDocumentOptions): Promise<void>;
  /**
   * Disables use of the network.
   *
   * @since 5.2.0
   */
  disableNetwork(options?: DisableNetworkOptions): Promise<void>;
  /**
   * Disables offline persistence.
   *
   * **Attention**: Must be called before any other Firestore method.
   *
   * @since 8.2.0
   */
  disablePersistence(options?: DisablePersistenceOptions): Promise<void>;
  /**
   * Enables offline persistence.
   *
   * **Attention**: Must be called before any other Firestore method.
   *
   * @since 8.2.0
   */
  enablePersistence(options?: EnablePersistenceOptions): Promise<void>;
  /**
   * Re-enables use of the network.
   *
   * @since 5.2.0
   */
  enableNetwork(options?: EnableNetworkOptions): Promise<void>;
  /**
   * Reads the collection referenced by the specified reference.
   *
   * @since 5.2.0
   */
  getCollection<T extends DocumentData = DocumentData>(
    options: GetCollectionOptions,
  ): Promise<GetCollectionResult<T>>;
  /**
   * Reads the collection group referenced by the specified reference.
   */
  getCollectionGroup<T extends DocumentData = DocumentData>(
    options: GetCollectionGroupOptions,
  ): Promise<GetCollectionGroupResult<T>>;
  /**
   * Fetches the number of documents in a collection.
   *
   * @since 6.4.0
   */
  getCountFromServer(
    options: GetCountFromServerOptions,
  ): Promise<GetCountFromServerResult>;
  /**
   * Reads the document referred to by the specified reference.
   *
   * @since 5.2.0
   */
  getDocument<T extends DocumentData = DocumentData>(
    options: GetDocumentOptions,
  ): Promise<GetDocumentResult<T>>;
  /**
   * Remove all listeners for this plugin.
   *
   * @since 5.2.0
   */
  removeAllListeners(): Promise<void>;
  /**
   * Remove a listener for document or collection snapshot events.
   *
   * @since 5.2.0
   */
  removeSnapshotListener(options: RemoveSnapshotListenerOptions): Promise<void>;
  /**
   * Writes to the document referred to by the specified reference.
   * If the document does not yet exist, it will be created.
   *
   * @since 5.2.0
   */
  setDocument(options: SetDocumentOptions): Promise<void>;
  /**
   * Terminates the Firestore instance. The next call to any other method starts a new instance.
   *
   * To clear the persistent storage while the app is running, call `terminate()`,
   * then `enablePersistence(...)` if the app uses it, then `clearPersistence()`.
   *
   * **Attention**: Snapshot listeners stop receiving updates and must be removed.
   * On Web, each listener is called one last time with an error.
   * Calls that are still running may fail or never resolve.
   * The new instance starts with the default settings. An app that uses `enablePersistence(...)`,
   * `disablePersistence()` or `useEmulator(...)` must call it again.
   *
   * @since 8.7.0
   */
  terminate(options?: TerminateOptions): Promise<void>;
  /**
   * Updates fields in the document referred to by the specified reference.
   *
   * @since 5.2.0
   */
  updateDocument(options: UpdateDocumentOptions): Promise<void>;
  /**
   * Instrument your app to talk to the Firestore emulator.
   *
   * @since 6.1.0
   */
  useEmulator(options: UseEmulatorOptions): Promise<void>;
  /**
   * Execute multiple write operations as a single batch.
   *
   * @since 6.1.0
   */
  writeBatch(options: WriteBatchOptions): Promise<void>;
}

/**
 * @since 5.2.0
 */
export interface SetDocumentOptions {
  /**
   * The reference as a string, with path components separated by a forward slash (`/`).
   *
   * @since 5.2.0
   * @example 'users/Aorq09lkt1ynbR7xhTUx'
   */
  reference: string;
  /**
   * An object containing the data for the new document.
   *
   * @since 5.2.0
   * @example { first: 'Alan', last: 'Turing', born: 1912 }
   */
  data: DocumentData;
  /**
   * Whether to merge the provided data with an existing document.
   *
   * @since 5.2.0
   * @example true
   * @default false
   */
  merge?: boolean;
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 5.2.0
 */
export interface AddDocumentOptions {
  /**
   * The reference as a string, with path components separated by a forward slash (`/`).
   *
   * @since 5.2.0
   * @example 'users'
   */
  reference: string;
  /**
   * An object containing the data for the new document.
   *
   * @since 5.2.0
   * @example { first: 'Alan', last: 'Turing', born: 1912 }
   */
  data: DocumentData;
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 5.2.0
 */
export interface AddDocumentResult {
  /**
   * The reference of the newly added document.
   *
   * @since 5.2.0
   */
  reference: DocumentReference;
}

/**
 * @since 5.2.0
 */
export interface GetDocumentOptions {
  /**
   * The reference as a string, with path components separated by a forward slash (`/`).
   *
   * @since 5.2.0
   */
  reference: string;
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 5.2.0
 */
export interface GetDocumentResult<T> {
  /**
   * The current document contents.
   *
   * @since 5.2.0
   */
  snapshot: DocumentSnapshot<T>;
}

/**
 * @since 5.2.0
 */
export interface UpdateDocumentOptions {
  /**
   * The reference as a string, with path components separated by a forward slash (`/`).
   *
   * @since 5.2.0
   */
  reference: string;
  /**
   * An object containing the data for the new document.
   *
   * @since 5.2.0
   * @example { first: 'Alan', last: 'Turing', born: 1912 }
   */
  data: DocumentData;
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 5.2.0
 */
export interface DeleteDocumentOptions {
  /**
   * The reference as a string, with path components separated by a forward slash (`/`).
   *
   * @since 5.2.0
   */
  reference: string;
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 6.1.0
 */
export interface WriteBatchOptions {
  /**
   * The operations to execute in the batch.
   *
   * @since 6.1.0
   */
  operations: WriteBatchOperation[];
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 6.1.0
 */
export interface WriteBatchOperation {
  /**
   * The type of operation.
   *
   * @since 6.1.0
   */
  type: 'set' | 'update' | 'delete';
  /**
   * The reference as a string, with path components separated by a forward slash (`/`).
   *
   * @since 6.1.0
   */
  reference: string;
  /**
   * An object containing the data for the new document.
   *
   * @since 6.1.0
   */
  data?: DocumentData;
  /**
   * An object to configure the set behavior.
   *
   * @since 7.3.0
   */
  options?: SetOptions;
}

/**
 * @since 7.3.0
 */
export interface SetOptions {
  /**
   * Whether a merge should be performed or the document should be overwritten.
   *
   * @since 7.3.0
   * @default false
   */
  merge?: boolean;
}

/**
 * @since 5.2.0
 */
export interface GetCollectionOptions {
  /**
   * The reference as a string, with path components separated by a forward slash (`/`).
   *
   * @since 5.2.0
   */
  reference: string;
  /**
   * The filter to apply.
   *
   * @since 5.2.0
   */
  compositeFilter?: QueryCompositeFilterConstraint;
  /**
   * Narrow or order the set of documents to retrieve, but do not explicitly filter for document fields.
   *
   * @since 5.2.0
   */
  queryConstraints?: QueryNonFilterConstraint[];
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 5.2.0
 */
export interface GetCollectionResult<T> {
  /**
   * The documents in the collection.
   *
   * @since 5.2.0
   */
  snapshots: DocumentSnapshot<T>[];
}

/**
 * @since 5.2.0
 */
export interface GetCollectionGroupOptions {
  /**
   * The reference as a string, with path components separated by a forward slash (`/`).
   *
   * @since 5.2.0
   */
  reference: string;
  /**
   * The filter to apply.
   *
   * @since 5.2.0
   */
  compositeFilter?: QueryCompositeFilterConstraint;
  /**
   * Narrow or order the set of documents to retrieve, but do not explicitly filter for document fields.
   *
   * @since 5.2.0
   */
  queryConstraints?: QueryNonFilterConstraint[];
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 5.2.0
 */
export interface GetCollectionGroupResult<T> {
  /**
   * The documents in the collection.
   *
   * @since 5.2.0
   */
  snapshots: DocumentSnapshot<T>[];
}

/**
 * @since 6.1.0
 */
export interface UseEmulatorOptions {
  /**
   * The emulator host without any port or scheme.
   *
   * Note when using a Android Emulator device: 10.0.2.2 is the special IP address to connect to the 'localhost' of the host computer.
   *
   * @since 6.1.0
   * @example "127.0.0.1"
   */
  host: string;
  /**
   * The emulator port.
   *
   * @since 6.1.0
   * @default 8080
   * @example 8080
   */
  port?: number;
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 6.2.0
 */
export interface SnapshotListenerOptions {
  /**
   * Include a change even if only the metadata of the query or of a document
   * changed.
   *
   * @since 6.2.0
   * @default false
   */
  readonly includeMetadataChanges?: boolean;
  /**
   * Set the source the query listens to.
   * The source `default` listens to both cache and server.
   *
   * Only available for Web.
   *
   * @since 6.2.0
   * @default "default"
   */
  readonly source?: 'default' | 'cache';
  /**
   * Control how pending server timestamps are returned in snapshots
   * that have not yet been acknowledged by the server.
   *
   * - `none`: pending server timestamps are returned as `null`.
   * - `estimate`: pending server timestamps are replaced with the
   *   local client's time estimate.
   * - `previous`: pending server timestamps are replaced with the
   *   previous value of the field (or `null` if there is no previous value).
   *
   * @since 8.3.0
   * @default "none"
   */
  readonly serverTimestamps?: 'estimate' | 'previous' | 'none';
}

/**
 * @since 5.2.0
 */
export interface AddDocumentSnapshotListenerOptions
  extends SnapshotListenerOptions {
  /**
   * The reference as a string, with path components separated by a forward slash (`/`).
   *
   * @since 5.2.0
   */
  reference: string;
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 5.2.0
 */
export type AddDocumentSnapshotListenerCallback<T> = (
  event: AddDocumentSnapshotListenerCallbackEvent<T> | null,
  error: any,
) => void;

/**
 * @since 5.2.0
 */
export type AddDocumentSnapshotListenerCallbackEvent<T> = GetDocumentResult<T>;

/**
 * @since 5.2.0
 */
export interface AddCollectionSnapshotListenerOptions
  extends SnapshotListenerOptions {
  /**
   * The reference as a string, with path components separated by a forward slash (`/`).
   *
   * @since 5.2.0
   */
  reference: string;
  /**
   * The filter to apply.
   *
   * @since 5.2.0
   */
  compositeFilter?: QueryCompositeFilterConstraint;
  /**
   * Narrow or order the set of documents to retrieve, but do not explicitly filter for document fields.
   *
   * @since 5.2.0
   */
  queryConstraints?: QueryNonFilterConstraint[];
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 5.2.0
 */
export type AddCollectionSnapshotListenerCallback<T> = (
  event: AddCollectionSnapshotListenerCallbackEvent<T> | null,
  error: any,
) => void;

/**
 * @since 5.2.0
 */
export type AddCollectionSnapshotListenerCallbackEvent<T> =
  GetCollectionResult<T>;

/**
 * @since 6.1.0
 */
export interface AddCollectionGroupSnapshotListenerOptions
  extends SnapshotListenerOptions {
  /**
   * The reference as a string, with path components separated by a forward slash (`/`).
   *
   * @since 6.1.0
   */
  reference: string;
  /**
   * The filter to apply.
   *
   * @since 6.1.0
   */
  compositeFilter?: QueryCompositeFilterConstraint;
  /**
   * Narrow or order the set of documents to retrieve, but do not explicitly filter for document fields.
   *
   * @since 6.1.0
   */
  queryConstraints?: QueryNonFilterConstraint[];
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 6.1.0
 */
export type AddCollectionGroupSnapshotListenerCallback<T> = (
  event: AddCollectionGroupSnapshotListenerCallbackEvent<T> | null,
  error: any,
) => void;

/**
 * @since 6.1.0
 */
export type AddCollectionGroupSnapshotListenerCallbackEvent<T> =
  GetCollectionGroupResult<T>;

/**
 * @since 5.2.0
 */
export type CallbackId = string;

/**
 * @since 5.2.0
 */
export interface RemoveSnapshotListenerOptions {
  /**
   * @since 5.2.0
   */
  callbackId: CallbackId;
}

/**
 * @since 6.4.0
 */
export interface GetCountFromServerOptions {
  /**
   * The reference as a string, with path components separated by a forward slash (`/`).
   *
   * @since 6.4.0
   */
  reference: string;
  /**
   * The filter to apply.
   *
   * @since 8.3.0
   */
  compositeFilter?: QueryCompositeFilterConstraint;
  /**
   * Narrow or order the set of documents to count, but do not explicitly filter for document fields.
   *
   * @since 8.3.0
   */
  queryConstraints?: QueryNonFilterConstraint[];
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 6.4.0
 */
export interface GetCountFromServerResult {
  /**
   * The number of documents in the collection.
   *
   * @since 6.4.0
   */
  count: number;
}

/**
 * @since 8.2.0
 */
export interface EnablePersistenceOptions {
  /**
   * The cache size in bytes.
   *
   * Must be `-1` (no limit) or at least `1048576` (1 MB).
   * A value that is not a whole number is ignored.
   *
   * On Web, the default is `41943040` (40 MB).
   *
   * @since 8.2.0
   * @default 104857600 (100 MB)
   */
  cacheSizeBytes?: number;
  /**
   * Whether to synchronize persistence across multiple tabs.
   *
   * Only available for Web.
   *
   * @since 8.2.0
   * @default false
   */
  synchronizeTabs?: boolean;
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 8.7.0
 */
export interface ClearPersistenceOptions {
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 8.7.0
 */
export interface DisableNetworkOptions {
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 8.7.0
 */
export interface DisablePersistenceOptions {
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 8.7.0
 */
export interface EnableNetworkOptions {
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 8.7.0
 */
export interface TerminateOptions {
  /**
   * The name of the Firebase app to use.
   * Initialize the app with the `initializeApp(...)` method of the Firebase App plugin first.
   *
   * If not set, the default app is used.
   *
   * @since 8.7.0
   * @example 'secondary'
   */
  appName?: string;
}

/**
 * @since 5.2.0
 */
export interface DocumentSnapshot<T> {
  /**
   * The document's identifier within its collection.
   *
   * @since 5.2.0
   */
  id: string;
  /**
   * The path of the document.
   *
   * @since 5.2.0
   */
  path: string;
  /**
   * An object containing the data for the document.
   *
   * Returns `null` if the document doesn't exist.
   *
   * @since 5.2.0
   */
  data: T | null;
  /**
   * Metadata about the snapshot, concerning its source and if it has local modifications.
   *
   * @since 6.2.0
   */
  metadata: SnapshotMetadata;
}

/**
 * @since 6.2.0
 */
export interface SnapshotMetadata {
  /**
   * True if the snapshot was created from cached data.
   *
   * @since 6.2.0
   */
  fromCache: boolean;
  /**
   * True if the snapshot was created from pending write data.
   *
   * @since 6.2.0
   */
  hasPendingWrites: boolean;
}

/**
 * @since 5.2.0
 */
export type QueryFilterConstraint =
  | QueryFieldFilterConstraint
  | QueryCompositeFilterConstraint;

/**
 * @since 5.2.0
 */
export type QueryNonFilterConstraint =
  | QueryOrderByConstraint
  | QueryLimitConstraint
  | QueryStartAtConstraint
  | QueryEndAtConstraint;

/**
 * @since 5.2.0
 */
export interface QueryCompositeFilterConstraint {
  /**
   * The type of the constraint.
   *
   * @since 5.2.0
   */
  type: 'and' | 'or';
  /**
   * The filters to apply.
   *
   * @since 5.2.0
   */
  queryConstraints: QueryFilterConstraint[];
}

/**
 * @since 5.2.0
 */
export type QueryConstraint =
  | QueryFieldFilterConstraint
  | QueryNonFilterConstraint;

/**
 * @since 5.2.0
 */
export interface QueryFieldFilterConstraint {
  /**
   * The type of the constraint.
   *
   * @since 5.2.0
   */
  type: 'where';
  /**
   * The path to compare.
   *
   * @since 5.2.0
   */
  fieldPath: string;
  /**
   * The operation string to apply.
   *
   * @since 5.2.0
   */
  opStr: QueryOperator;
  /**
   * The value for comparison.
   *
   * @since 5.2.0
   */
  value: any;
}

/**
 * @since 5.2.0
 */
export interface QueryOrderByConstraint {
  /**
   * The type of the constraint.
   *
   * @since 5.2.0
   */
  type: 'orderBy';
  /**
   * The path to compare.
   *
   * @since 5.2.0
   */
  fieldPath: string;
  /**
   * The direction to sort by.
   *
   * @since 5.2.0
   */
  directionStr: OrderByDirection;
}

/**
 * @since 5.2.0
 */
export interface QueryLimitConstraint {
  /**
   * The type of the constraint.
   *
   * @since 5.2.0
   */
  type: 'limit' | 'limitToLast';
  /**
   * The maximum number of items to return.
   * Must be a whole number.
   * A value above `2147483647` is treated as `2147483647`.
   *
   * @since 5.2.0
   */
  limit: number;
}

/**
 * @since 5.2.0
 */
export interface QueryStartAtConstraint {
  /**
   * The type of the constraint.
   *
   * @since 5.2.0
   */
  type: 'startAt' | 'startAfter';
  /**
   * The reference to start at or after as a string, with path components separated by a forward slash (`/`).
   *
   * **Attention**: This requires an additional document read.
   *
   * @since 5.2.0
   * @example 'users/Aorq09lkt1ynbR7xhTUx'
   */
  reference: string;
}

/**
 * @since 5.2.0
 */
export interface QueryEndAtConstraint {
  /**
   * The type of the constraint.
   *
   * @since 5.2.0
   */
  type: 'endAt' | 'endBefore';
  /**
   * The reference as to end at or before as a string, with path components separated by a forward slash (`/`).
   *
   * **Attention**: This requires an additional document read.
   *
   * @since 5.2.0
   * @example 'users/Aorq09lkt1ynbR7xhTUx'
   */
  reference: string;
}

/**
 * @since 5.2.0
 */
export interface DocumentData {
  /**
   * A mapping between a field and its value.
   *
   * @since 5.2.0
   */
  [field: string]: any;
}

/**
 * @since 5.2.0
 */
export type QueryOperator =
  | '<'
  | '<='
  | '=='
  | '>='
  | '>'
  | '!='
  | 'array-contains'
  | 'array-contains-any'
  | 'in'
  | 'not-in';

/**
 * @since 5.2.0
 */
export type QueryConstraintType =
  | 'where'
  | 'orderBy'
  | 'limit'
  | 'limitToLast'
  | 'startAt'
  | 'startAfter'
  | 'endAt'
  | 'endBefore';

/**
 * @since 5.2.0
 */
export type OrderByDirection = 'desc' | 'asc';

/**
 * Represents a Firestore Timestamp as a plain marker object.
 *
 * @since 8.2.0
 */
export interface FirestoreTimestamp {
  /**
   * @since 8.2.0
   */
  __type__: 'timestamp';
  /**
   * @since 8.2.0
   */
  seconds: number;
  /**
   * @since 8.2.0
   */
  nanoseconds: number;
}

/**
 * Represents a Firestore GeoPoint as a plain marker object.
 *
 * @since 8.2.0
 */
export interface FirestoreGeoPoint {
  /**
   * @since 8.2.0
   */
  __type__: 'geopoint';
  /**
   * @since 8.2.0
   */
  latitude: number;
  /**
   * @since 8.2.0
   */
  longitude: number;
}

/**
 * Represents a Firestore DocumentReference as a plain marker object.
 *
 * @since 8.3.0
 */
export interface FirestoreDocumentReference {
  /**
   * @since 8.3.0
   */
  __type__: 'documentReference';
  /**
   * The document's identifier within its collection.
   *
   * @since 8.3.0
   */
  id: string;
  /**
   * The path of the document.
   *
   * @since 8.3.0
   */
  path: string;
}

/**
 * Represents a Firestore Bytes value as a plain marker object.
 *
 * @since 8.3.0
 */
export interface FirestoreBytes {
  /**
   * @since 8.3.0
   */
  __type__: 'bytes';
  /**
   * The base64-encoded bytes value.
   *
   * @since 8.3.0
   */
  bytes: string;
}

/**
 * Represents a special numeric value (`NaN`, `Infinity`, or `-Infinity`) as
 * a plain marker object, since these values are not JSON-serializable and
 * cannot be transferred over the Capacitor bridge as regular numbers.
 *
 * @since 8.3.0
 */
export interface FirestoreNumber {
  /**
   * @since 8.3.0
   */
  __type__: 'number';
  /**
   * The string representation of the special numeric value.
   *
   * @since 8.3.0
   */
  value: 'NaN' | 'Infinity' | '-Infinity';
}

/**
 * Represents a Firestore server timestamp sentinel as a plain marker object.
 *
 * @since 8.2.0
 */
export interface FirestoreServerTimestamp {
  /**
   * @since 8.2.0
   */
  __type__: 'serverTimestamp';
}

/**
 * Represents a Firestore arrayUnion operation as a plain marker object.
 *
 * @since 8.2.0
 */
export interface FirestoreArrayUnion {
  /**
   * @since 8.2.0
   */
  __type__: 'arrayUnion';
  /**
   * @since 8.2.0
   */
  elements: any[];
}

/**
 * Represents a Firestore arrayRemove operation as a plain marker object.
 *
 * @since 8.2.0
 */
export interface FirestoreArrayRemove {
  /**
   * @since 8.2.0
   */
  __type__: 'arrayRemove';
  /**
   * @since 8.2.0
   */
  elements: any[];
}

/**
 * Represents a Firestore delete field sentinel as a plain marker object.
 *
 * @since 8.2.0
 */
export interface FirestoreDelete {
  /**
   * @since 8.2.0
   */
  __type__: 'delete';
}

/**
 * Represents a Firestore increment operation as a plain marker object.
 *
 * @since 8.2.0
 */
export interface FirestoreIncrement {
  /**
   * @since 8.2.0
   */
  __type__: 'increment';
  /**
   * @since 8.2.0
   */
  operand: number;
}
