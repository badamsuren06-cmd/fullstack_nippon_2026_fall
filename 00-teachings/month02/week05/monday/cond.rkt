;; 1. Функцийн тодорхойлолт
(define (get-age-category age)
  (cond
    [(and (> age 0) (<= age 12)) "baby"]
    [(and (> age 13) (<= age 19)) "teenager"]
    [(and (> age 20) (<= age 65)) "adult"]
    [(> age 65) "senior"]
    [else "invalid age"]))

;; 2. check-expect шалгалтууд (Test cases)
(check-expect (get-age-category 5) "baby")
(check-expect (get-age-category 12) "baby")
(check-expect (get-age-category 15) "teenager")
(check-expect (get-age-category 19) "teenager")

(check-expect (get-age-category 30) "adult")
(check-expect (get-age-category 65) "adult")

(check-expect (get-age-category 70) "senior")

;; Завсрын болон буруу утгуудын шалгалт
(check-expect (get-age-category 13) "invalid age")
(check-expect (get-age-category -5) "invalid age")
