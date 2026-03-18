"""
pages/login_page.py
-------------------
Page Object for the SauceDemo login page.
"""

from selenium.webdriver.common.by import By
from selenium.webdriver.remote.webdriver import WebDriver
from utils.helpers import enter_text, click_element, get_text, pause


class LoginPage:
    # ── Locators ────────────────────────────────────────────────────────── #
    LOGO_TEXT       = (By.CLASS_NAME,  "login_logo")
    USERNAME_FIELD  = (By.ID,          "user-name")
    PASSWORD_FIELD  = (By.ID,          "password")
    LOGIN_BUTTON    = (By.ID,          "login-button")

    def __init__(self, driver: WebDriver):
        self.driver = driver

    # ── Actions ─────────────────────────────────────────────────────────── #

    def get_logo_text(self) -> str:
        """Return the text shown in the login logo (e.g. 'Swag Labs')."""
        return get_text(self.driver, *self.LOGO_TEXT)

    def login(self, username: str = "standard_user",
              password: str = "secret_sauce") -> None:
        """Fill credentials and submit the login form."""
        enter_text(self.driver, *self.USERNAME_FIELD, username)
        enter_text(self.driver, *self.PASSWORD_FIELD, password)
        pause(0.8)
        click_element(self.driver, *self.LOGIN_BUTTON)
