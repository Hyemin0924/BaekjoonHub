-- 코드를 입력하세요
SELECT hour(DATETIME) as HOUR, count(*) as COUNT FROM ANIMAL_OUTS WHere hour(DATETIME)>=9 and hour(DATETIME) <=19 Group by hour(DATETIME) Order by hour(DATETIME); 