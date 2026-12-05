import { WebPlugin } from '@capacitor/core';
// The Crashlytics Web SDK is in preview. With a namespace import, the build
// of an app keeps working if Firebase removes one of the functions.
import * as firebaseCrashlytics from 'firebase/crashlytics';

import type {
  CustomKeyAndValue,
  DidCrashOnPreviousExecutionResult,
  FirebaseCrashlyticsPlugin,
  IsEnabledResult,
  LogOptions,
  RecordExceptionOptions,
  SetCustomKeyOptions,
  SetEnabledOptions,
  SetUserIdOptions,
  StackFrame,
} from './definitions';

export class FirebaseCrashlyticsWeb
  extends WebPlugin
  implements FirebaseCrashlyticsPlugin
{
  public async crash(): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async setCustomKey(_options: SetCustomKeyOptions): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async setUserId(_options: SetUserIdOptions): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async log(options: LogOptions): Promise<void> {
    firebaseCrashlytics.log(
      firebaseCrashlytics.getCrashlytics(),
      options.message,
    );
  }

  public async setEnabled(_options: SetEnabledOptions): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async isEnabled(): Promise<IsEnabledResult> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async didCrashOnPreviousExecution(): Promise<DidCrashOnPreviousExecutionResult> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async sendUnsentReports(): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async deleteUnsentReports(): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async recordException(options: RecordExceptionOptions): Promise<void> {
    firebaseCrashlytics.recordError(
      firebaseCrashlytics.getCrashlytics(),
      this.createError(options),
      this.createAttributes(options.keysAndValues),
    );
  }

  private createAttributes(
    keysAndValues: CustomKeyAndValue[] = [],
  ): Record<string, CustomKeyAndValue['value']> {
    const attributes: Record<string, CustomKeyAndValue['value']> = {};
    for (const { key, value } of keysAndValues) {
      attributes[key] = value;
    }
    return attributes;
  }

  private createError({ message, stacktrace }: RecordExceptionOptions): Error {
    const error = new Error(message);
    if (stacktrace) {
      const lines = stacktrace.map(frame => this.createStackLine(frame));
      error.stack = [String(error), ...lines].join('\n');
    }
    return error;
  }

  private createStackLine({
    functionName,
    fileName,
    lineNumber,
    columnNumber,
  }: StackFrame): string {
    const location =
      [fileName, lineNumber, columnNumber]
        .filter(part => part !== undefined)
        .join(':') || '<anonymous>';
    // The line has the format of a stack trace of Chrome.
    return functionName
      ? `    at ${functionName} (${location})`
      : `    at ${location}`;
  }
}
