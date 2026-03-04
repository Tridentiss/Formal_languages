Calculator - EBN Grammar
________________________

Statement  -> Expr

Expr       -> Mul { ('+' | '-') Mul }

Mul        -> Pow { ('*' | '/') Pow }

Pow        -> Term [ '^' Term ]

Term       -> NUMBER | "(" Expr ")"

NUMBER     -> [0-9]+
