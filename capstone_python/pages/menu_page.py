"""
pages/menu_page.py
------------------
Page Object for the SauceDemo side-navigation menu.
"""

from selenium.webdriver.common.by import By
from selenium.webdriver.remote.webdriver import WebDriver
from utils.helpers import click_element, wait_for_element, pause


class MenuPage:
    # ── Locators ────────────────────────────────────────────────────────── #
    LOGOUT_LINK  = (By.ID, "logout_sidebar_link")
    MENU_CLOSE   = (By.ID, "react-burger-cross-btn")

    def __init__(self, driver: WebDriver):
        self.driver = driver

    # ── Actions ─────────────────────────────────────────────────────────── #

    def logout(self) -> None:
        """Wait for menu to animate open, then click Logout."""
        pause(1.0)   # let the slide-in animation finish
        click_element(self.driver, *self.LOGOUT_LINK)
        pause(1.0)
