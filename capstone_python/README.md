# Capstone Python – Selenium Test Suite
## SauceDemo End-to-End Tests (pytest + Page Object Model)

---

## Project Structure

```
capstone_python/
├── drivers/                  ← Place chromedriver.exe here (see Step 2)
├── pages/
│   ├── login_page.py         ← Login page POM
│   ├── inventory_page.py     ← Products page POM
│   ├── cart_page.py          ← Cart page POM
│   └── menu_page.py          ← Side-nav menu POM
├── tests/
│   └── test_login.py         ← All 4 test cases
├── utils/
│   ├── driver.py             ← Chrome WebDriver factory
│   └── helpers.py            ← Generic reusable functions
├── reports/                  ← HTML report + screenshots (auto-created)
├── conftest.py               ← pytest fixtures (browser setup/teardown)
├── pytest.ini                ← pytest configuration
└── requirements.txt          ← Python dependencies
```

---

## Setup Instructions (IntelliJ IDEA)

### Step 1 – Install Python dependencies
Open the terminal in IntelliJ (`View → Tool Windows → Terminal`) and run:

```bash
pip install -r requirements.txt
```

### Step 2 – Add ChromeDriver (REQUIRED)

1. Open Chrome and go to `chrome://settings/help` – note your Chrome version (e.g. **145.x.x.x**)
2. Download the matching ChromeDriver from:
   👉 https://googlechromelabs.github.io/chrome-for-testing/
3. Extract the ZIP and copy **chromedriver.exe** into the `drivers/` folder:

```
capstone_python/
└── drivers/
    └── chromedriver.exe    ← place it here
```

### Step 3 – Configure IntelliJ to use pytest
1. Go to **File → Settings → Tools → Python Integrated Tools**
2. Set **Default test runner** to `pytest`
3. Click OK

### Step 4 – Run tests

**Option A – Terminal (recommended):**
```bash
pytest
```

**Option B – Run with verbose output:**
```bash
pytest -v -s
```

**Option C – Right-click** `test_login.py` in the Project panel → **Run pytest in test_login**

---

## Test Cases

| # | Test Name                  | What it verifies                          |
|---|----------------------------|-------------------------------------------|
| 1 | test_01_verify_swag_labs_text | 'Swag Labs' text visible on login page  |
| 2 | test_02_add_item_to_cart   | Login + Add first item → cart badge = 1   |
| 3 | test_03_verify_item_in_cart | Cart page shows the added item           |
| 4 | test_04_logout             | Burger menu → Logout → back on login page |

---

## Reports & Screenshots

After each run:
- **HTML Report:** `reports/report.html` – open in any browser
- **Screenshots:** `reports/*.png` – captured at key test steps

---

## Credentials Used
| Field    | Value           |
|----------|-----------------|
| Username | standard_user   |
| Password | secret_sauce    |
