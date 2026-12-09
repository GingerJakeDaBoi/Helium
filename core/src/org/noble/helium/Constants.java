package org.noble.helium;

public class Constants {
  public static class Engine {
    public static final String prettyName = "Helium";
    public static final String build = "Helium-INDEV";
  }

  public static class Player {
    public static final float defaultSpeed = 60.0f;
    public static final float fastSpeed = 120.0f;
    public static final float jumpVerticalVelocity = 60.0f;
    public static final float terminalVelocity = 100.0f;
    public static final float gravity = (float) Math.pow(9.81,2); //9.81^2 is real gravity
    public static final float mouseSensitivity = 10f;
  }
}
