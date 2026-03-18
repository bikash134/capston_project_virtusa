"""
conftest.py
-----------
Pytest configuration and fixtures shared across all test modules.
"""

import pytest
from utils.driver import get_driver
from utils.helpers import open_url, take_screenshot

BASE_URL = "https://www.saucedemo.com/"


@pytest.fixture(scope="module")
def setup():
    """
    Module-scoped fixture:
      • Launches Chrome once for all tests in the module.
      • Navigates to the SauceDemo URL.
      • Yields the driver to each test.
      • Takes a final screenshot and quits on teardown.
    """
    print("\n[fixture] Launching browser …")
    driver = get_driver(slow_mode=True)
    open_url(driver, BASE_URL)

    yield driver

    # ── Teardown ──────────────────────────────────────────────────────── #
    print("\n[fixture] Teardown: closing browser.")
    try:
        take_screenshot(driver, "final_state")
    except Exception:
        pass
    driver.quit()
