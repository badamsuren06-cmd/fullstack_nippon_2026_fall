;; The first three lines of this file were inserted by DrRacket. They record metadata
;; about the language level of this file in a form that our tools can easily process.
#reader(lib "htdp-beginner-reader.ss" "lang")((modname lesson) (read-case-sensitive #t) (teachpacks ()) (htdp-settings #(#t constructor repeating-decimal #f #t none #f () #f)))
;; Tuesday Week 02

;; (Доорх 10-тын тоололд байгаа бутархай тоонуудыг 2-тын тооллын бутархай тоонд  хөрвүүлээрэй)
;; ITPEC-1 0.5-ыг хоёртын бутархай болго.
;; Solution: 0.1

;; ITPEC-2 0.375-ыг хоёртын бутархай болго.
;; Solution:
;; 1. 0.375 × 2 = 0.75 -> 0
;; 2. 0.75 x 2 = 1.5 -> 1
;; 3. 0.5 x 2 = 1 -> 1
;; 0.375(10) => 0.011(2)

;; ITPEC-3 0.8125-ыг хоёртын бутархай болго.
;; Solution:
;; 1. 0.8125 × 2 = 1.625 -> 1
;; 2. 0.625 x 2 = 1.25 -> 1
;; 3. 0.25 x 2 = 0.5 -> 0
;; 4. 0.5 x 2 = 1 -> 1
;; 0.8125(10) => 0.1101 (2)

;; 0.110 110 110 .....
;; 0.(110)


;; Boolean operation

;; and, or , not
(and (> 10 5) (< 3 1)) ;; #f
(or (= 4 4) (> 2 9))          ; #t
(not (even? 7))               ; #t
(and (>= 75 60) (>= 90 80))   ; #t


;; Exercises

(check-expect (and #t #t) #t)
(check-expect (and #t #f) #f)
(check-expect (or #f #f) #f)
(check-expect (or #f #t) #t)
(check-expect (not #t) #f)
(check-expect (not #f) #t)
(check-expect (and (> 8 3) (even? 10)) #t)
(check-expect (or (< 1 0) (= 6 (+ 3 3))) #t)
(check-expect (not (positive? -2)) #t)
(check-expect (and (>= 60 60) (>= 79 80)) #f)

;; Ex01
;; ;; in-range? : Number -> Boolean
;; n нь 1-ээс 10 хүртэл (хоёр талдаа орно) бол #t
(define (in-range? a)
  (and (>= a 1) (<= a 10)))

(check-expect (in-range? 5) #t)
(check-expect (in-range? 1) #t)    ; доод хил
(check-expect (in-range? 10) #t)   ; дээд хил
(check-expect (in-range? 0) #f)    ; доод хилийн гадна
(check-expect (in-range? 11) #f)   ; дээд хилийн гадна

;; Ex03
;; teen? : Number -> Boolean
(define (teen? age)
  (and (>= age 13) (<= age 19)))
;; age 13-аас 19 хүртэл (хоёр талдаа орно) бол #t
(check-expect (teen? 13) #t)
(check-expect (teen? 19) #t)
(check-expect (teen? 12) #f)
(check-expect (teen? 20) #f)

;; Ex04
;; weekend? : Number -> Boolean
(define (weekend? date)
  (or (= date 6) (= 7 date)))
;; долоо хоногийн өдрийн дугаар (1 = Даваа ... 7 = Ням) 6 эсвэл 7 бол #t
(check-expect (weekend? 6) #t)
(check-expect (weekend? 7) #t)
(check-expect (weekend? 5) #f)

;; Ex05
;; scholarship? : Number Number -> Boolean
(define (scholarship? score attendance)
  (and (>= score 90) (>= attendance 80)))
;; score 90 ба түүнээс дээш, attendance 80 ба түүнээс дээш бол #t
(check-expect (scholarship? 90 80) #t)
(check-expect (scholarship? 89 100) #f)
(check-expect (scholarship? 100 79) #f)

;; Ex06
;; not-passing? : Number -> Boolean
(define (not-passing? score)
  (not (>= score 60)))
;; Даваагийн passing-score?-г not-оор урвуулна
(check-expect (not-passing? 59) #t)
(check-expect (not-passing? 60) #f)


;; IF
(define (adult-or-minor age)
  (if (>= age 18)
      "adult"
      "minor"))
(check-expect (adult-or-minor 30) "adult")
(check-expect (adult-or-minor 18) "adult")   ; хил
(check-expect (adult-or-minor 17) "minor")   ; хилийн доор

;; Exercises IF
;; Ex01
;; even-or-odd : Number -> String
(define (even-or-odd number)
  (if (even? number)
      "even"
      "odd"))

;; тэгш бол "even", сондгой бол "odd"
(check-expect (even-or-odd 4) "even")
(check-expect (even-or-odd 7) "odd")
(check-expect (even-or-odd 0) "even")

;; Ex02
;; pass-or-fail : Number -> String
(define (pass-or-fail score)
  (if (>= score 60)
      "pass"
      "fail"))
;; score 60 ба түүнээс дээш бол "pass", үгүй бол "fail"
(check-expect (pass-or-fail 60) "pass")
(check-expect (pass-or-fail 59) "fail")

;; Ex03
;; shipping-fee : Number -> Number
(define (shipping-fee amount)
  (if (>= amount 50000) 0 3000))

;; захиалгын дүн 50000 ба түүнээс их бол хүргэлт 0, үгүй бол 3000
(check-expect (shipping-fee 50000) 0)
(check-expect (shipping-fee 49999) 3000)

;; Ex04
;; ;; free-shipping? : Number -> Boolean
(define (free-shipping? amount)
  (>= amount 50000))   ; if хэрэггүй

;; дүн 50000 ба түүнээс их бол #t. if ашиглахгүйгээр бич.
(check-expect (free-shipping? 50000) #t)
(check-expect (free-shipping? 49999) #f)

;; Ex05
;; larger : Number Number -> Number
(define (larger a b)
  (if (>= a b)
      a
      b))

;; хоёр тооны их нь
(check-expect (larger 3 8) 8)
(check-expect (larger 8 3) 8)
(check-expect (larger 5 5) 5)

;; Ex06
;; absolute-value : Number -> Number
(define (absolute-value n)
  (if (< n 0)
      (- 0 n)
      n))

;; сөрөг бол эсрэг тэмдэгтэй болгоно, үгүй бол хэвээр
(check-expect (absolute-value -4) 4)
(check-expect (absolute-value 4) 4)
(check-expect (absolute-value 0) 0)

;; function composition
(define (scholarship-label score attendance)
  (if (scholarship? score attendance) "scholarship" "regular"))
;; scholarship-label : Number Number -> String
;; score, attendance → тэтгэлэгт тэнцвэл "scholarship", үгүй бол "regular"
(check-expect (scholarship-label 95 85) "scholarship")
(check-expect (scholarship-label 90 80) "scholarship")
(check-expect (scholarship-label 89 80) "regular")
(check-expect (scholarship-label 90 79) "regular")

;; COND ELSE
;; grade : Number -> String
;; 0–100 оноог үсгэн дүн болгоно
(define (grade score)
  (cond
    [(>= score 90) "A"]
    [(>= score 80) "B"]
    [(>= score 70) "C"]
    [(>= score 60) "D"]
    [else "F"]))

(check-expect (grade 90) "A")   ; хил
(check-expect (grade 89) "B")   ; хилийн доор

