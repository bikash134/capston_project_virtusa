"""
helpers.py
----------
Generic reusable helper / utility functions shared across all test files.
"""

import time
from selenium.webdriver.remote.webdriver import WebDriver
from selenium.webdriver.remote.webelement import WebElement
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.webdriver.common.by import By


# ── Slow-down delay between actions (seconds) ─────────────────────────────── #
STEP_DELAY = 1.2


def pause(seconds: float = STEP_DELAY) -> None:
    """Sleep for `seconds` to make execution visually observable."""
    time.sleep(seconds)


# ── Navigation ────────────────────────────────────────────────────────────── #

def open_url(driver: WebDriver, url: str) -> None:
    """Navigate to a URL and wait briefly."""
    driver.get(url)
    pause(1.5)


# ── Element retrieval ─────────────────────────────────────────────────────── #

def wait_for_element(driver: WebDriver,
                     by: str,
                     locator: str,
                     timeout: int = 15) -> WebElement:
    """
    Explicit wait: return element once it is visible in the DOM.

    Args:
        driver:  WebDriver instance
        by:      e.g. By.ID, By.XPATH, By.CSS_SELECTOR
        locator: the locator string
        timeout: seconds to wait before raising TimeoutException

    Returns:
        WebElement once visible.
    """
    return WebDriverWait(driver, timeout).until(
        EC.visibility_of_element_located((by, locator))
    )


def wait_for_clickable(driver: WebDriver,
                       by: str,
                       locator: str,
                       timeout: int = 15) -> WebElement:
    """Explicit wait: return element once it is clickable."""
    return WebDriverWait(driver, timeout).until(
        EC.element_to_be_clickable((by, locator))
    )


# ── Actions ───────────────────────────────────────────────────────────────── #

def click_element(driver: WebDriver, by: str, locator: str) -> None:
    """Wait until clickable, then click."""
    element = wait_for_clickable(driver, by, locator)
    pause()
    element.click()
    pause()


def enter_text(driver: WebDriver, by: str, locator: str, text: str) -> None:
    """Clear the field, type text, then pause."""
    element = wait_for_element(driver, by, locator)
    pause(0.5)
    element.clear()
    element.send_keys(text)
    pause(0.5)


# ── Assertions ────────────────────────────────────────────────────────────── #

def get_text(driver: WebDriver, by: str, locator: str) -> str:
    """Return the visible text of an element."""
    element = wait_for_element(driver, by, locator)
    return element.text.strip()


def is_text_present(driver: WebDriver, text: str) -> bool:
    """Return True if `text` appears anywhere in the page source."""
    return text in driver.page_source


def is_element_present(driver: WebDriver, by: str, locator: str) -> bool:
    """Return True if an element exists in the DOM (no wait)."""
    return len(driver.find_elements(by, locator)) > 0


def take_screenshot(driver: WebDriver, name: str) -> None:
    """Save a screenshot to the reports/ folder."""
    import os
    base = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
    path = os.path.join(base, "reports", f"{name}.png")
    os.makedirs(os.path.dirname(path), exist_ok=True)
    driver.save_screenshot(path)
    print(f"[screenshot] saved → {path}")
