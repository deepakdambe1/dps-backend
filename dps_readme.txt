
===================================================================================================

===================================================================================================

===================================================================================================

===================================================================================================

===================================================================================================

===================================================================================================

===================================================================================================

===================================================================================================

===================================================================================================

===================================================================================================

===================================================================================================

===================================================================================================

===================================================================================================

===================================================================================================
[
      {
        "id" : 1,
        "username" : "9876543210",
        "password" : "xxx",
        "role" : "ADMIN",
        "first_name" : "aaa",
        "last_name" : "zzz",
        "mobile_no" : "9876543210",
        "aadhar_card" : "123456789",
        "city" : "pune",
        "area" : "pune",
        "gender" : "MALE",
        "created_at" : "2025-12-27T17:28:00.239039",
        "last_login_at" : null,
        "doctor" : null,
        "patient" : null
      },
  {
    "id" : 2,
    "username" : "9876543211",
    "password" : "ZZZ",
    "role" : "DOCTOR",
    "first_name" : "bbb",
    "last_name" : "yyy",
    "mobile_no" : "9876543211",
    "aadhar_card" : "123456788",
    "city" : "pune",
    "area" : "pune",
    "gender" : "FEMALE",
    "created_at" : "2025-12-27T17:38:21.841293",
    "last_login_at" : null,
    "doctor" : null,
    "patient" : null
  }
]
===================================================================================================
DO $$ DECLARE
    r RECORD;
BEGIN
    FOR r IN (SELECT tablename FROM pg_tables WHERE schemaname = 'public') LOOP
        EXECUTE 'DROP TABLE IF EXISTS public.' || quote_ident(r.tablename) || ' CASCADE';
    END LOOP;
END $$;
===================================================================================================
{
  "id": 0,
  "username": "string (max 12 chars, unique)",
  "password": "string (max 12 chars)",
  "role": "string (max 10 chars)",
  "firstName": "string (max 25 chars)",
  "lastName": "string (max 25 chars)",
  "mobileNo": "string (max 12 chars)",
  "aadharCard": "string (max 12 chars)",
  "city": "string (max 25 chars)",
  "area": "string (max 25 chars)",
  "gender": "MALE | FEMALE | OTHER",
  "createdAt": "2025-12-05T10:30:00",
  "lastLoginAt": "2025-12-05T10:30:00",
  "doctor": {
    "id": 0,
    "degree": "string",
    "specialization": "string",
    "phone": "string",
    "email": "string",
    "receptionID": "string",
    "doctorID": "string",
    "clinicOpenTime": "string",
    "clinicCloseTime": "string",
    "apmmntDuration": 0,
    "createdBy": "string",
    "createdAt": "2025-12-05T10:30:00",
    "user": {}
  },
  "patient": {
    "id": 0,
    "height": 0.0,
    "bloodGroup": "string",
    "maritalStatus": "string",
    "medicalHistory": "string",
    "createdBy": "string",
    "createdAt": "2025-12-05T10:30:00",
    "user": {}
  }
}

===================================================================================================
create a Audit model with below fields and associated controller, service, repo. also add new changeset for Audit  DB in changelog-dec-25.yaml file.


ID 
actionType 
ExceptionDetails 
createdAt 
createdBy 
status 

DoctorID (One to one mapping with Doctor table)
PatientID (One to one mapping with Patient table)


===================================================================================================

create a Appointment  model with below fields and associated controller, service, repo. also add new changeset for Appointment  DB in changelog-dec-25.yaml file.

ID 
DoctorID (One to one mapping with Doctor table)
PatientID (One to one mapping with Patient table)
AppointTime 
Symptoms 
status 
docMobNo 
createdBy 
createdAt 


===================================================================================================
create a visit model with below fields and associated controller, service, repo. also add new changeset for visit DB in changelog-dec-25.yaml file.
ID 
DoctorID (One to one mapping with Doctor table)
PatientID (One to one mapping with Patient table)
VisitTime 
Symptoms 
DocObservation 
Prescription 
Treatment 
Reports 
Weight 
BP 
Suger 
DoctorFees 
UploadReport


===================================================================================================
