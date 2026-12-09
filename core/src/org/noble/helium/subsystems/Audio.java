package org.noble.helium.subsystems;

import games.rednblack.miniaudio.MASound;
import games.rednblack.miniaudio.MiniAudio;
import org.noble.helium.Helium;
import org.noble.helium.HeliumIO;

import java.util.ArrayList;

public class Audio extends Subsystem {
  private static Audio instance = null;
  private boolean isEnabled;
  private final MiniAudio miniAudio;
  private final ArrayList<MASound> queuedSounds;
  private final ArrayList<MASound> instantSounds;

  private Audio() {
    miniAudio = new MiniAudio();
    isEnabled = true;
    queuedSounds = new ArrayList<>();
    instantSounds = new ArrayList<>();
    HeliumIO.println("Audio", "Audio subsystem initialized");
  }

  /**
   * The only way to access the Audio class
   * @return The audio subsystem
   */
  public static Audio getInstance() {
    if(instance == null) {
      instance = new Audio();
    }
    return instance;
  }

  /**
   *
   * @return Is any sort of audio supposed to be playing
   */
  public boolean isEnabled() {
    return isEnabled;
  }

  /**
   * Play a sound instantly
   * @param sound Name of a sound in assets/audio/
   */
  public void playSound(String sound) {
    instantSounds.add(miniAudio.createSound("assets/audio/" + sound));
  }

  /**
   * Queue a sound to play
   * @param sound Name of a sound in assets/audio
   */
  public void queueSound(String sound) {
    queuedSounds.add(miniAudio.createSound("assets/audio/" + sound));
  }

  /**
   * Queue a list of sounds to play
   * @param sounds List of strings containing sounds in assets/audio
   */
  public void queueSounds(String[] sounds) {
    for(String sound : sounds) {
      queueSound(sound);
    }
  }

  @Override
  public void update() {
    //Handle sounds that are supposed to play one-after-another
    if(!queuedSounds.isEmpty()) {
      if(queuedSounds.get(0).isEnd()) {
        queuedSounds.get(0).dispose();
        queuedSounds.remove(0);
      } else if(!queuedSounds.get(0).isPlaying()) {
        queuedSounds.get(0).play();
      }
    }

    //Handle instantaneous sounds
    for(MASound sound : instantSounds) {
      if(sound.isEnd()) {
        sound.dispose();
        instantSounds.remove(sound);
        break;
      } else if (!sound.isPlaying()) {
        sound.play();
      }
    }

    //TODO: Pause the sounds without stopping the engine, this is temporary.
    Helium.State gameState = Helium.getInstance().getState();
    if(gameState == Helium.State.PAUSE && isEnabled()) {
      isEnabled = false;
      miniAudio.stopEngine();
    } else if (gameState == Helium.State.PLAY && !isEnabled()) {
      isEnabled = true;
      miniAudio.startEngine();
    }
  }

  @Override
  public void dispose() {
    miniAudio.dispose();
  }
}
