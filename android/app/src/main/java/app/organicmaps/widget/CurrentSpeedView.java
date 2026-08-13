package app.organicmaps.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Pair;
import androidx.annotation.Nullable;
import app.organicmaps.R;
import app.organicmaps.sdk.util.StringUtils;

public class CurrentSpeedView extends BaseSignView
{
  private double mSpeedMps = -1.0;
  private String mSpeedStr = "--";
  private boolean mAlert = false;

  public CurrentSpeedView(Context ctx, @Nullable AttributeSet attrs)
  {
    super(ctx, attrs);

    setBorderWidthRatio(0.1f);
    setBorderInsetRatio(0.05f);

    try (TypedArray a = ctx.getTheme().obtainStyledAttributes(attrs, R.styleable.CurrentSpeedView, 0, 0))
    {
      int bg = a.getColor(R.styleable.CurrentSpeedView_currentSpeedBackgroundColor, DefaultValues.BACKGROUND_COLOR);
      int bd = a.getColor(R.styleable.CurrentSpeedView_currentSpeedBorderColor, DefaultValues.BORDER_COLOR);
      int tc = a.getColor(R.styleable.CurrentSpeedView_currentSpeedTextColor, DefaultValues.TEXT_COLOR);
      int alert = a.getColor(R.styleable.CurrentSpeedView_currentSpeedAlertColor, DefaultValues.ALERT_COLOR);
      int textAlert =
          a.getColor(R.styleable.CurrentSpeedView_currentSpeedTextAlertColor, DefaultValues.TEXT_ALERT_COLOR);
      setColors(bg, bd, alert, tc, textAlert);

      if (isInEditMode())
      {
        mSpeedMps = a.getInt(R.styleable.CurrentSpeedView_currentSpeedEditModeCurrentSpeed, 50);
        mSpeedStr = Integer.toString((int) mSpeedMps);
      }
    }
  }

  public void setCurrentSpeed(double mps)
  {
    setCurrentSpeed(mps, false);
  }

  public void setCurrentSpeed(double mps, boolean exceeded)
  {
    mSpeedMps = mps;
    mAlert = exceeded;
    if (mps < 0)
    {
      mSpeedStr = "--";
      mAlert = false;
    }
    else
    {
      Pair<String, String> su = StringUtils.nativeFormatSpeedAndUnits(mps);
      mSpeedStr = su.first;
    }
    requestLayout();
    configureTextSize();
    invalidate();
  }

  @Nullable
  @Override
  protected String getValueString()
  {
    return mSpeedStr;
  }

  @Override
  protected boolean isAlert()
  {
    return mAlert;
  }

  private interface DefaultValues
  {
    int BACKGROUND_COLOR = 0xFFFFFFFF;
    int BORDER_COLOR = 0xFF000000;
    int TEXT_COLOR = 0xFF000000;
    int ALERT_COLOR = 0xFFDE241B;
    int TEXT_ALERT_COLOR = 0xFFFFFFFF;
  }
}
