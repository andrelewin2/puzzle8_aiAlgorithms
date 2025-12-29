;creates a board in the starting state
;(setf board (make-array '(3 3) :initial-contents '((5 7 1) (6 8 4) (0 3 2))))
(setf board (make-array '(3 3) :initial-contents '((1 2 3) (0 4 5) (6 7 8))))
;(setf board (make-array '(3 3) :initial-contents '((5 7 0) (2 1 6) (4 8 3))))

;creates a reference for the goal state
(setf goal (make-array '(3 3) :initial-contents '((0 1 2) (3 4 5) (6 7 8))))

;prints a board state
(defun print-board (state)
        (terpri)
        (dotimes (i 3)
                (dotimes (j 3)
                        (if (= j 2)
                                (format t "~A~%" (aref state i j))
                                (format t "~A|" (aref state i j))))
                (format t "-+-+-~%"))
        (terpri))

;checks if two boards are equal
(defun board-equals (x y)
        (dotimes (i 3)
                (dotimes (j 3)
                        (when (/= (aref x i j) (aref y i j)) (return-from board-equals nil)))) 'T)

;finds the index of the zero (empty) position
(defun find-zero (board)
        (dotimes (i 3)
                (dotimes (j 3)
                        (when (= 0 (aref board i j)) (return-from find-zero (cons i j))))))

;copies a board so we can modify without side-effects
(defun copy-array (board)
        (setf result (make-array '(3 3)))
        (dotimes (i 3)
                (dotimes (j 3)
                        (setf (aref result i j) (aref board i j))))
        (return-from copy-array result))

;moves a tile down into the zero (empty) space
(defun move-down (board zero-pos)
        (setf result (copy-array board))
        (setf (aref result (car zero-pos) (cdr zero-pos)) (aref board (- (car zero-pos) 1) (cdr zero-pos)))
        (setf (aref result (- (car zero-pos) 1) (cdr zero-pos)) 0)
;       (return-from move-down (list board result))
        (return-from move-down (list result)))

;moves a tile up into the zero (empty) space
(defun move-up (board zero-pos)
        (setf result (copy-array board))
        (setf (aref result (car zero-pos) (cdr zero-pos)) (aref board (+ (car zero-pos) 1) (cdr zero-pos)))
        (setf (aref result (+ (car zero-pos) 1) (cdr zero-pos)) 0)
;       (return-from move-up (list board result))
        (return-from move-up (list result)))

;moves a tile right into the zero (empty) space
(defun move-right (board zero-pos)
        (setf result (copy-array board))
        (setf (aref result (car zero-pos) (cdr zero-pos)) (aref board (car zero-pos) (- (cdr zero-pos) 1)))
        (setf (aref result (car zero-pos) (- (cdr zero-pos) 1)) 0)
;       (return-from move-right (list board result))
        (return-from move-right (list result)))

;moves a tile left into the zero (empty) space
(defun move-left (board zero-pos)
        (setf result (copy-array board))
        (setf (aref result (car zero-pos) (cdr zero-pos)) (aref board (car zero-pos) (+ (cdr zero-pos) 1)))
        (setf (aref result (car zero-pos) (+ (cdr zero-pos) 1)) 0)
;       (return-from move-left (list board result))
        (return-from move-left (list result)))

;lists all of the possible moves from a given board
(defun list-moves (board zero-pos)
        (setf result '())
        (when (> (car zero-pos) 0) (setf result (append result (move-down board zero-pos))))
        (when (< (car zero-pos) 2) (setf result (append result (move-up board zero-pos))))
        (when (> (cdr zero-pos) 0) (setf result (append result (move-right board zero-pos))))
        (when (< (cdr zero-pos) 2) (setf result (append result (move-left board zero-pos))))
        (return-from list-moves result))

;finds the zero position and then uses it to list all of the possible moves from the given board
(defun expand (board)
        (setf zero-location (find-zero board))
        (list-moves board zero-location))


; ;2
(defun breadth-first-search (board) ; returns node or nil
        ; every node will be a list with the (path-to-state, state)
        (setq current-node (cons (list board) (list board)))
        (when (board-equals board goal) ; if the board originally is the goal board then it returns the board
                (return-from breadth-first-search (car current-node)))
        (setq frontier (list current-node))
        (setq reached (cdr current-node))
        (loop
                (when (equal (list-length frontier) 0)
                        (return-from breadth-first-search nil)) ; return nil if frontier ends up empty
                (setq current-node (pop frontier))
                (setq current-path (car current-node))
                (setq current-state (cadr current-node))
                (setq children (expand current-state)) ; expands the current node into children
                (dolist
                 (child-count (loop for child-count from 0 to (- (list-length children) 1) collect child-count))
                        (setq each-child-state (nth child-count children))
                        (setq each-child-path (append current-path (list each-child-state)))
                        (setq each-child (list each-child-path each-child-state))
                        (when (board-equals each-child-state goal)
                                ; if one of the children are equal to the goal then return the path
                                (return-from breadth-first-search each-child-path))
                        (when (not (search (list each-child-state) reached :test 'board-equals))
                                 ; if its not in the reached then add it to the frontier and reached
                                (setq frontier (append frontier (list each-child)))
                                (setq reached (append reached (list each-child-state))))))
        (return-from breadth-first-search nil))


; ;3
(defun dequeue (queue) ; FIFO
; is a dequeue to effectively make the frontier a queue; returns queue and hold in a list
        (setf object (car (last queue)))
        (setf queue (rest queue))
(print "q") (print queue)
        (return-from dequeue (list queue object)))
(defun depth-first-search (board) ; returns node or nil
        ; every node will be a list with the (path-to-state, state)
        (setq current-node (cons (list board) (list board)))
        (when (board-equals board goal) ; if the board originally is the goal board then it returns the board
                (return-from depth-first-search (car current-node)))
        (setq frontier (list current-node))
        (setq reached (cdr current-node))
        (loop
                (when (equal (list-length frontier) 0)
                        (return-from depth-first-search nil)) ; return nil if frontier ends up empty
;(print "1 fron") (print frontier)
                (setq new-frontier-and-object (dequeue frontier))
                (setq frontier (car new-frontier-and-object))
;(print "2 fron") (print frontier)
                (setq current-node (cadr new-frontier-and-object))
                (setq current-path (car current-node))
                (setq current-state (cadr current-node))
                (setq children (expand current-state)) ; expands the current node into children
                (dolist
                 (child-count (loop for child-count from 0 to (- (list-length children) 1) collect child-count))
                        (setq each-child-state (nth child-count children))
                        (setq each-child-path (append current-path (list each-child-state)))
                        (setq each-child (list each-child-path each-child-state))
                        (when (board-equals each-child-state goal)
                                ; if one of the children are equal to the goal then return the path
                                (return-from depth-first-search each-child-path))
                        (when (not (search (list each-child-state) reached :test 'board-equals))
                                 ; if its not in the reached then add it to the frontier and reached
                                (setq frontier (append frontier (list each-child)))
                                (setq reached (append reached (list each-child-state))))))
        (return-from depth-first-search nil))


; ;4
(defun depth-limited-search (problem L) ; returns node, nil, or "cutoff"
        ; every node will be a list with the (path-to-state, state)
        (setq current-node (cons (list board) (list board)))
        (when (board-equals board goal) ; if the board originally is the goal board then it returns the board
                (return-from depth-limited-search (car current-node)))
        (setq frontier (list current-node))
        (setq reached (cdr current-node))
        (loop
                (when (equal (list-length frontier) 0)
                        (return-from depth-limited-search nil)) ; return nil if frontier ends up empty
                (setq current-node (pop frontier))
                (setq current-path (car current-node))
                (setq current-state (cadr current-node))
                (setq children (expand current-state)) ; expands the current node into children
                (setq current-state (cadr current-node))
                (if (> (list-length current-path) L) ; checks the depth
                        (return "cutoff") ; if the depth is reached, return "cutoff"
                        (when ; if the depth isn't reached then continue like breadth first search
                                (dolist
                                 (child-count (loop for child-count from 0 to (- (list-length children) 1)
                                  collect child-count))
                                        (setq each-child-state (nth child-count children))
                                        (setq each-child-path (append current-path (list each-child-state)))
                                        (setq each-child (list each-child-path each-child-state))
                                        (when (board-equals each-child-state goal)
                                                ; if one of the children are equal to the goal then return the path
                                                (return-from depth-limited-search each-child-path))
                                        (when (not (search (list each-child-state) reached :test 'board-equals))
                                                 ; if its not in the reached then add it to the frontier and reached
                                                (setq frontier (append frontier (list each-child)))
                                                (setq reached (append reached (list each-child-state)))))))))
(defun iterative-deepening-search (board)
        (setq deepest-depth
                (loop for depth-count from 0 to (/ most-positive-fixnum (expt 10 3)) collect depth-count))
        (dolist (depth-count deepest-depth)
                (setq result (depth-limited-search board depth-count))
                (when (and (not (equal result "cutoff")) result)
                        (return-from iterative-deepening-search result))))


; ;6
(defun get-distance (piece y-piece x-piece)     ; gets the manhattan distance of the piece
        (dotimes (y-goal 3)
                (dotimes (x-goal 3)
                        (when (equal (aref goal y-goal x-goal) piece)
                                (return-from get-distance
                                        (+ (abs (- y-goal y-piece)) (abs (- x-goal x-piece))))))))
(defun get-cost (board) ; gets the cost of board
        (setq sum 0)
        (dotimes (y 3)  (dotimes (x 3)
                (setq current-piece (aref board y x))
                (when (not (equal (aref board y x) 0))
                        (setq piece-cost (get-distance current-piece y x))
                        (incf sum piece-cost))))
        (return-from get-cost sum))
(defun greedy-best-first-search (board) ; returns node or nil
        ; every node will be a list with the (path-to-state, state, cost)
        (setq current-node (list (list board) board (get-cost board)))
        (when (board-equals board goal) ; if the board originally is the goal board then it returns the board
                (return-from greedy-best-first-search (car current-node)))
        (setq frontier (list current-node))
        (setq reached (list (cadr current-node)))
        (loop
                (when (or (equal (list-length frontier) 0) (not frontier))
                        (return-from greedy-best-first-search nil)) ; return nil if frontier ends up empty
                (setq current-node (pop frontier))
                (setq current-path (car current-node))
                (setq current-state (cadr current-node))
                (setq current-cost (caddr current-node))
                (setq children (expand current-state)) ; expands the current node into children
                (setq children-nodes '())
                (setq children-nodes-cost '())
                (dolist
                 (child-count (loop for child-count from 0 to (- (list-length children) 1) collect child-count))
                        (setq each-child-state (nth child-count children))
                        (setq each-child-path (append current-path (list each-child-state)))
                        (setq each-child-cost (get-cost each-child-state))
                        (setq each-child (list each-child-path each-child-state each-child-cost))
                        (when (equal each-child-cost 0)
                                ; if one of the children are equal to the goal then return the path
                                (return-from greedy-best-first-search each-child-path))
                        (when (not (search (list each-child-state) reached :test 'board-equals))
                                ; if its not the reached then add it to child nodes and reached
                                (setq children-nodes (append children-nodes (list each-child)))
                                (setq children-nodes-cost (append children-nodes-cost (list each-child-cost)))
                                (setq reached (append reached (list each-child-state)))))
                (setq min-child-cost (list 0 current-cost))
                (dolist ; find the child node with the lowest cost in terms of index
                 (child-count (loop for child-count from 0 to (- (list-length children-nodes) 1)
                  collect child-count))
                        (setq each-child-cost (nth child-count children-nodes-cost))
                        (when (< each-child-cost (cadr min-child-cost))
                                (setq min-child-cost (list child-count each-child-cost))))
                        ; if it decreases then add the lowest to frontier
                (setq frontier (append frontier (list (nth (car min-child-cost) children-nodes)))))
        (return-from greedy-best-first-search nil))



(print-board board)
(print-board goal)

;(print (breadth-first-search board))
;(print (depth-first-search board))
(print (iterative-deepening-search board))
(print (greedy-best-first-search board))
