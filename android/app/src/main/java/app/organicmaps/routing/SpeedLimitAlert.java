package app.organicmaps.routing;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.preference.PreferenceManager;
import app.organicmaps.R;
import app.organicmaps.sdk.util.StringUtils;

/**
 * Compares the vehicle speed with the posted road speed limit.
 */
public final class SpeedLimitAlert
{
  private SpeedLimitAlert() {}

  /**
   * @param speedLimit formatted speed limit in the user's units (0 or less means unknown/unlimited)
   * @param currentSpeed formatted current speed in the same units
   */
  public static boolean isExceeded(int speedLimit, int currentSpeed)
  {
    return speedLimit > 0 && currentSpeed > speedLimit;
  }

  public static boolean isExceededMps(double speedLimitMps, double currentSpeedMps)
  {
    if (speedLimitMps <= 0 || currentSpeedMps < 0)
      return false;
    return isExceeded(StringUtils.nativeFormatSpeed(speedLimitMps),
                      StringUtils.nativeFormatSpeed(currentSpeedMps));
  }

  public static boolean isAlarmEnabled(@NonNull Context context)
  {
    return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(
        context.getString(R.string.pref_speed_alarm), true);
  }

  public static void setAlarmEnabled(@NonNull Context context, boolean enabled)
  {
    PreferenceManager.getDefaultSharedPreferences(context)
        .edit()
        .putBoolean(context.getString(R.string.pref_speed_alarm), enabled)
        .apply();
  }
}
