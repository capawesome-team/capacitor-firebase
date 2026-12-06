import { WebPlugin } from '@capacitor/core';
import type { ConsentSettings } from 'firebase/analytics';
import {
  getAnalytics,
  logEvent,
  setAnalyticsCollectionEnabled,
  setConsent,
  setUserId,
  setUserProperties,
} from 'firebase/analytics';

import type {
  FirebaseAnalyticsPlugin,
  GetAppInstanceIdResult,
  InitiateOnDeviceConversionMeasurementWithEmailAddressOptions,
  InitiateOnDeviceConversionMeasurementWithPhoneNumberOptions,
  InitiateOnDeviceConversionMeasurementWithHashedEmailAddressOptions,
  InitiateOnDeviceConversionMeasurementWithHashedPhoneNumberOptions,
  IsEnabledResult,
  LogEventOptions,
  LogTransactionOptions,
  SetConsentOptions,
  SetCurrentScreenOptions,
  SetEnabledOptions,
  SetSessionTimeoutDurationOptions,
  SetUserIdOptions,
  SetUserPropertyOptions,
} from './definitions';
import { ConsentStatus } from './definitions';

export class FirebaseAnalyticsWeb
  extends WebPlugin
  implements FirebaseAnalyticsPlugin
{
  private static errorConsentStatusInvalid =
    'The consent status must be GRANTED or DENIED.';
  private static errorConsentTypeMissing =
    'At least one consent type must be provided.';

  public async getAppInstanceId(): Promise<GetAppInstanceIdResult> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async setConsent(options: SetConsentOptions): Promise<void> {
    const consentSettings = this.createConsentSettings(options);
    setConsent(consentSettings);
  }

  public async setUserId(options: SetUserIdOptions): Promise<void> {
    const analytics = getAnalytics();
    setUserId(analytics, options.userId);
  }

  public async setUserProperty(options: SetUserPropertyOptions): Promise<void> {
    const analytics = getAnalytics();
    setUserProperties(analytics, {
      [options.key]: options.value,
    });
  }

  public async setCurrentScreen(
    options: SetCurrentScreenOptions,
  ): Promise<void> {
    const analytics = getAnalytics();
    logEvent(analytics, 'screen_view', {
      firebase_screen: options.screenName || undefined,
      firebase_screen_class: options.screenClassOverride || undefined,
    });
  }

  public async logEvent(options: LogEventOptions): Promise<void> {
    const analytics = getAnalytics();
    logEvent(analytics, options.name, options.params);
  }

  public async logTransaction(_options: LogTransactionOptions): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async setSessionTimeoutDuration(
    _options: SetSessionTimeoutDurationOptions,
  ): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async setEnabled(_options: SetEnabledOptions): Promise<void> {
    const analytics = getAnalytics();
    setAnalyticsCollectionEnabled(analytics, _options.enabled);
  }

  public async isEnabled(): Promise<IsEnabledResult> {
    const enabled = (window as any)['ga-disable-analyticsId'] === true;
    return {
      enabled,
    };
  }

  public async resetAnalyticsData(): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async initiateOnDeviceConversionMeasurementWithEmailAddress(
    _options: InitiateOnDeviceConversionMeasurementWithEmailAddressOptions,
  ): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async initiateOnDeviceConversionMeasurementWithPhoneNumber(
    _options: InitiateOnDeviceConversionMeasurementWithPhoneNumberOptions,
  ): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async initiateOnDeviceConversionMeasurementWithHashedEmailAddress(
    _options: InitiateOnDeviceConversionMeasurementWithHashedEmailAddressOptions,
  ): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async initiateOnDeviceConversionMeasurementWithHashedPhoneNumber(
    _options: InitiateOnDeviceConversionMeasurementWithHashedPhoneNumberOptions,
  ): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  private createConsentSettings(options: SetConsentOptions): ConsentSettings {
    const consentStatusesBySdkKey = {
      ad_personalization: options.adPersonalization,
      ad_storage: options.adStorage,
      ad_user_data: options.adUserData,
      analytics_storage: options.analyticsStorage,
      functionality_storage: options.functionalityStorage,
      personalization_storage: options.personalizationStorage,
      security_storage: options.securityStorage,
    };
    if (
      Object.values(consentStatusesBySdkKey).every(
        status => status === undefined,
      )
    ) {
      throw new Error(FirebaseAnalyticsWeb.errorConsentTypeMissing);
    }
    const consentSettings: ConsentSettings = {};
    for (const [consentType, consentStatus] of Object.entries(
      consentStatusesBySdkKey,
    )) {
      if (consentStatus === undefined) {
        continue;
      }
      if (
        consentStatus !== ConsentStatus.Granted &&
        consentStatus !== ConsentStatus.Denied
      ) {
        throw new Error(FirebaseAnalyticsWeb.errorConsentStatusInvalid);
      }
      consentSettings[consentType] =
        consentStatus === ConsentStatus.Granted ? 'granted' : 'denied';
    }
    return consentSettings;
  }
}
