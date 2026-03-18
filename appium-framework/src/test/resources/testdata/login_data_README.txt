Create login_data.xlsx with sheet name: LoginTests
Columns: email | password | expectedResult | expectedError

Example rows:
user@example.com    | Password@123   | PASS |
wrong@example.com   | wrongpass      | FAIL | Invalid credentials
user@example.com    |                | FAIL | Please enter your credentials
