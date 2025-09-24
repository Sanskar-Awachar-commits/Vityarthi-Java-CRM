CCRM Usage Guide
Sample Data Files
The test-data folder should contain the following CSV files:

students.csv

id,fullName,regNo,email
S001,John Doe,1001,john.doe@ccrm.edu
S002,Jane Smith,1002,jane.smith@ccrm.edu
S003,Peter Jones,1003,peter.jones@ccrm.edu

courses.csv

code,title,credits
CS101,Introduction to Programming,3
MA202,Calculus II,4
PH301,Quantum Mechanics,3

Command-Line Workflow
Launch the application from the src directory:
java edu.ccrm.cli.Main

Main Menu:
The application will display a main menu with options for managing students, courses, enrollment, and file operations.

Importing Data:

Select option 4 for "File Operations".

Choose option 1 to import students.csv.

Choose option 2 to import courses.csv.

Managing Data:

Select option 1 to manage students.

Select 2 to list all students, which will show the imported data.

Performing Operations:

Select option 3 to manage enrollment and grades.

Choose 1 to enroll a student in a course.

Choose 2 to record a grade.

Choose 3 to print a student's transcript.

Backup Data:

From the File Operations menu, choose option 4 to perform a backup. This will create a timestamped folder inside the data/backup directory.

Choose option 5 to see the size of the backup folder.