package org.noble.helium.subsystems.input;

import com.badlogic.gdx.Gdx;

public class Action {
  final int keyCode;
  private final InputFunction function;
  private final InputType inputType;

  public Action(int keyCode, InputFunction action, InputType inputType) {
    this.keyCode = keyCode;
    function = action;
    this.inputType = inputType;
  }

  public boolean shouldFire() {
    if(inputType == InputType.PRESSED) {
      return Gdx.input.isKeyPressed(keyCode);
    } else if(inputType == InputType.RELEASED) {
      return !Gdx.input.isKeyPressed(keyCode);
    } else if(inputType == InputType.JUST_PRESSED) {
      return Gdx.input.isKeyJustPressed(keyCode);
    }
    return false;
  }

  public InputFunction getFunction() {
    return function;
  }

  public enum InputFunction {
    STRAFE_LEFT, STRAFE_RIGHT, STRAFE_FORWARD, STRAFE_BACKWARD, MOVE_FASTER, MOVE_STANDARD, TOGGLE_PAUSE,
    TOGGLE_FULLSCREEN, JUMP
  }

  public enum InputType {
    PRESSED, RELEASED, JUST_PRESSED
  }
}
