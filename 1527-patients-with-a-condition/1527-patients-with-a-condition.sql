# Write your MySQL query statement below
select patient_id, Patient_name, conditions 
from patients
where conditions like "DIAB1%" or conditions like "% DIAB1%";