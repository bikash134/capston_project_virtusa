import os
from selenium import webdriver
from selenium.webdriver.chrome.service import Service


def get_driver(slow_mode: bool = True) -> webdriver.Chrome:
    options = webdriver.ChromeOptions()
    options.add_argument("--start-maximized")
    options.add_argument("--disable-notifications")
    options.add_argument("--disable-popup-blocking")
    options.add_argument("--no-sandbox")
    options.add_argument("--disable-dev-shm-usage")

    # Direct path to manually placed chromedriver.exe
    base_dir = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
    driver_path = os.path.join(base_dir, "drivers", "chromedriver.exe")

    if not os.path.exists(driver_path):
        raise FileNotFoundError(
            f"chromedriver.exe not found at: {driver_path}\n"
            "Download it from https://googlechromelabs.github.io/chrome-for-testing/ "
            "and place it in the drivers/ folder."
        )

    print(f"[driver] Using: {driver_path}")
    service = Service(executable_path=driver_path)
    driver = webdriver.Chrome(service=service, options=options)

    if slow_mode:
        driver.implicitly_wait(10)

    return driver