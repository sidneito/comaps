package app.organicmaps.routing;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class SpeedLimitAlertTest
{
  @Test
  public void exceeded_whenFasterThanLimit()
  {
    assertTrue(SpeedLimitAlert.isExceeded(60, 61));
    assertTrue(SpeedLimitAlert.isExceeded(80, 100));
  }

  @Test
  public void notExceeded_atOrBelowLimit()
  {
    assertFalse(SpeedLimitAlert.isExceeded(60, 60));
    assertFalse(SpeedLimitAlert.isExceeded(60, 59));
    assertFalse(SpeedLimitAlert.isExceeded(80, 0));
  }

  @Test
  public void notExceeded_whenLimitUnknownOrUnlimited()
  {
    assertFalse(SpeedLimitAlert.isExceeded(0, 120));
    assertFalse(SpeedLimitAlert.isExceeded(-1, 50));
  }
}
