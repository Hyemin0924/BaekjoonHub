-- 코드를 입력하세요
SELECT NAME, DATETIME FROM ANIMAL_INS WHERe animal_id not in (Select animal_id from animal_outs) Order by datetime limit 3;