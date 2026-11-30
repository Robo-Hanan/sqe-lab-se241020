# Test Plan: University Student Portal - Course Registration Module

## 1. Introduction
This plan describes how the Course Registration module of the University Student Portal will be tested. It covers adding courses, dropping courses, and system validations.

## 2. Objectives
- Verify that students can successfully register for available courses.
- Verify that the system correctly enforces business rules (course capacity, maximum course limits, duplicate prevention).
- Ensure students can drop courses within the allowed timeframe.

## 3. Scope
**In scope:** Course addition, course dropping, capacity checks, duplicate checks, and credit/course limits.
**Out of scope:** Fee payment processing, grade generation, and professor portal functionalities.

## 4. Requirements to be Tested
| ID | Requirement |
|----|-------------|
| REQ-01 | A logged-in student can add a course that is open and has seats available. |
| REQ-02 | The system shall not allow adding a course that is full. |
| REQ-03 | The system shall not allow a student to register for more than 6 courses in a semester. |
| REQ-04 | The system shall not allow adding the same course twice. |
| REQ-05 | A student can drop a registered course before the drop deadline. |

## 5. Test Approach
- Manual testing using test cases documented in a spreadsheet.
- Both positive and negative test cases will be executed.
- **Boundary Value Analysis (BVA)** will be used for REQ-03 (testing exactly 6 courses, and then the 7th course).
- Defects will be recorded in GitHub Issues.

## 6. Test Environment
- Windows laptop with the latest Google Chrome.
- Test site of the Student Portal (not the live production site).
- Test accounts: Student ID S1001 (password Pass@123).
- Test Data: Pre-configured courses (some with 0 seats, some with available seats).

## 7. Roles
| Role | Name | Responsibility |
|------|------|----------------|
| Test Lead | Abdul Hanan | Prepares the plan, designs RTM, and reviews results |
| Tester | Abdul Hanan | Writes and executes the test cases |

## 8. Schedule
| Activity | Day |
|----------|-----|
| Write test cases and RTM | Day 1 to 2 |
| Run the test cases | Day 3 to 4 |
| Report the results | Day 5 |

## 9. Entry and Exit Criteria
**Entry:** Requirements approved, test site ready, test accounts created, course database populated with test data.
**Exit:** All test cases run, no open High priority defects, and RTM shows 100% requirement coverage.

## 10. Risks
| Risk | Mitigation |
|------|------------|
| Test site database is wiped | Request developers to take a database snapshot before testing |
| Course capacity limits are hard to simulate | Ask developers to temporarily lower course capacities to 1 or 2 for testing |

## 11. Deliverables
Test plan (Markdown), Test cases (Excel), RTM (Excel), and Defect list (GitHub Issues).