package org.noble.helium;

import com.badlogic.gdx.Gdx;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.ComputerSystem;
import oshi.hardware.HardwareAbstractionLayer;
import oshi.software.os.OperatingSystem;

/**
 * Exposes system information for quick access
 */
public class SystemInformation {
  private static SystemInformation instance;
  private final String osName;
  private final String osVersion;
  private final String cpuName;
  private final String gpuName;
  private final String gpuVendor;
  private final String javaVersion;
  private final String javaVendor;
  private final String manufacturer;
  private final int cpuCores;
  private final int ramMB;
  private final int glVersionMajor;
  private final int glVersionMinor;

  private SystemInformation() {
    SystemInfo si = new SystemInfo();
    HardwareAbstractionLayer hal = si.getHardware();
    OperatingSystem os = si.getOperatingSystem();
    CentralProcessor cpu = hal.getProcessor();
    ComputerSystem system = hal.getComputerSystem();

    osName = os.getFamily();
    manufacturer = system.getManufacturer();
    osVersion = os.getVersionInfo().getVersion();
    cpuName = cpu.getProcessorIdentifier().getName();
    cpuCores = cpu.getLogicalProcessorCount();
    gpuName = Gdx.graphics.getGLVersion().getRendererString();
    gpuVendor = Gdx.graphics.getGLVersion().getVendorString();
    javaVersion = System.getProperty("java.version");
    javaVendor = System.getProperty("java.vendor");
    ramMB = (int) (Runtime.getRuntime().maxMemory() / 1024 / 1024);
    glVersionMajor = Gdx.graphics.getGLVersion().getMajorVersion();
    glVersionMinor = Gdx.graphics.getGLVersion().getMinorVersion();
  }

  public static SystemInformation getInstance() {
    if (instance == null) {
      instance = new SystemInformation();
    }
    return instance;
  }

  public String getOSName() {
    return osName;
  }

  public String getCPUName() {
    return cpuName;
  }

  public String getGPUName() {
    return gpuName;
  }

  public String getGPUVendor() {
    return gpuVendor;
  }

  public int getRAMMB() {
    return ramMB;
  }

  public int getCPUCores() {
    return cpuCores;
  }

  public int getGLVersionMajor() {
    return glVersionMajor;
  }

  public int getGLVersionMinor() {
    return glVersionMinor;
  }

  public String getJavaVersion() {
    return javaVersion;
  }

  public String getJavaVendor() {
    return javaVendor;
  }

  public String getOSVersion() {
    return osVersion;
  }

  public String getSystemManufacturer() {
    return manufacturer;
  }
}
