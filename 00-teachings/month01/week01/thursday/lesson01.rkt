;; The first three lines of this file were inserted by DrRacket. They record metadata
;; about the language level of this file in a form that our tools can easily process.
#reader(lib "htdp-beginner-reader.ss" "lang")((modname lesson01) (read-case-sensitive #t) (teachpacks ()) (htdp-settings #(#t constructor repeating-decimal #f #t none #f () #f)))
; Thursday (2026-10-01) -- comment (сэтгэгдэл)
; values -- утга
5
-6
1.6
"Hello World"
true

; arithmetic operation -> expression → result

(+ 3 4) ; (+ 3 4) → 7
(- 10 6)
(* 5 8)
(/ 20 4)
(+ 100 50)
(- 30 12)
(* 7 6)
(/ 81 9)
; many numbers
(+ 1 2 3)
(+ 10 20 30)
(* 2 3 4)
(- 20 5 3)
(/ 100 2 5)
; nested expression
(+ (* 2 3) 4)

; (* 2 3 -> syntax error
(* 2 3)

; (* 4)
; (sign operator operand)
(+ 2 3)

; define - тодорхойлох - keyword буюу түлхүүр үг
; 
(define age 40)
age ; хувьсагч variable
; Examples : өөрийнхөө нэр болоод мэргэжлийг тодорхойлоод утга оноогоод хэвлэж харуулна уу
(define name "khangaikhuu")
name ; call/usage
(define job "Software Engineer")
job 

; Ex01
; width, height гэдгийг тодорхойлоод 4 5 утгууд онооно уу
; тухайн нэрнүүдийг ашиглан тоонуудын нийлбэрийг олно уу.
; Expected output 9 байх ёстой.
; Дараа нь үржүүлээд үр дүнг нь 20 болгож харуулна уу
(define width 4)
(define height 5)
(+ width height) ; 9
(* width height) ; 20
; Ex02
; price, quantity нэрэнд 100, 3 утгуудыг оноогоод түүний нийт үнийг нь олж хэвлэж харуулна уу
(define price 100)
(define quantity 3)
(* price quantity)

; Ex03
; salary, bonus нэрнүүдэд 1500, 300 утгуудыг оноогоод сарын эцэст хэдий их цалин авахаа тооцоолно уу
(define salary 1500)
(define bonus 300)
(+ salary bonus)

;
(* height height)
(* width width)
; 4 * 4 = 16/

; Functions
;; square гэдэг функц тодорхойлох
;; x -ийг функцын параметр
;; INPUT - x
;; FUNCTION PROCESS -> (* x x) 
(define (square x)
  (* x x))

;; output???
(square 5) ; 25
(square 12)
(square 11231231231231)

;; Ex04
;; double гэдэг нэртэй 1 параметр аваад түүний утгыг double-даг функц бичнэ үү
;; түүнийгээ 4, 8, -35 гэдэг аргументуудаар тестэлж үр дүнг нь шалгаарай.
(define (double x)
  (* 2 x))
(double 4)
(double 8)
(double -35)
;; Expected output : 4 -> 8,

;; Ex05
;; triple гэдэг нэртэй 1 параметр аваад түүний утгыг 3 дахин өсгөдөг функц бичнэ үү
;; түүнийгээ өөрийн дурын 2 аргументаар тестэлж үр дүнг нь шалгаарай.
(define (triple x)
  (* 3 x))
(triple 5)
(triple 15)
;; Ex06
;; add-ten гэдэг нэртэй 1 параметр аваад түүний утгыг 10аар нэмэгдүүлдэг функц бичнэ үү
;; түүнийгээ өөрийн дурын 2 аргументаар тестэлж үр дүнг нь шалгаарай.
(define (add-ten x)
  (+ 10 x))
(add-ten 10)

;; Multiple parameters
;; two parametered function
;; тэгш өнцөгтийн талбайг олох - width * height
(define (calculate-area-rectangle width height)
  (* width height))


(calculate-area-rectangle 5 6)

;; Ex07
;; calculate-perimiter-rectangle функц бичнэ үү
;; P = 2 * (a + b)
(define (calculate-perimiter-rectangle a b)
  (* 2 (+ a b)))

(calculate-perimiter-rectangle 10 5)

;; Ex08
;; calculate-circle-area гэдэг функц бичнэ үү
;; A =  3.14 * radius * radius
(define (calculate-circle-area radius)
  (* 3.14 radius radius))

(calculate-circle-area 10)