"""Gom kết quả JUnit thành một annotation để QA tool đọc qua GitHub API."""
import glob
import json
import os
import xml.etree.ElementTree as ET

tests = {}
for path in glob.glob("app/build/test-results/testDebugUnitTest/*.xml"):
    for case in ET.parse(path).getroot().iter("testcase"):
        failure = case.find("failure")
        name = f"{case.get('classname')}.{case.get('name')}"
        tests[name] = None if failure is None else failure.get("message", "")[:200]

report = {"build": "PASS" if os.environ.get("BUILD") == "success" else "FAIL", "tests": tests}
message = json.dumps(report, ensure_ascii=False, separators=(",", ":")).replace("%", "%25")
print(f"::notice title=qa-results::{message}")
