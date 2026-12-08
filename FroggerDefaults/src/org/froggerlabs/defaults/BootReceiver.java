package org.froggerlabs.defaults;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;

/**
 * Applies defaults that framework and SettingsProvider resources cannot express.
 *
 * The panel flashes green when the refresh rate drops and comes back, so the
 * minimum refresh rate defaults to 120 Hz. It is only written when the setting
 * does not exist yet (first boot or after a factory reset), so a value chosen
 * by the user is never overwritten.
 */
public class BootReceiver extends BroadcastReceiver {
    // Settings.System.MIN_REFRESH_RATE is hidden API
    private static final String MIN_REFRESH_RATE = "min_refresh_rate";
    private static final float DEFAULT_MIN_REFRESH_RATE = 120f;

    @Override
    public void onReceive(Context context, Intent intent) {
        ContentResolver cr = context.getContentResolver();
        try {
            Settings.System.getFloat(cr, MIN_REFRESH_RATE);
        } catch (Settings.SettingNotFoundException e) {
            Settings.System.putFloat(cr, MIN_REFRESH_RATE, DEFAULT_MIN_REFRESH_RATE);
        }
    }
}
