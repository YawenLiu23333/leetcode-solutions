class Solution:
    def asteroidCollision(self, asteroids: list[int]) -> list[int]:
        stack = []
        for a in asteroids:
            if a > 0:
                stack.append(a)
            
            if a < 0:
                remain = True
                while stack and stack[-1] > 0:
                    if stack[-1] > -a:
                        remain = False
                        break
                    elif stack[-1] == -a:
                        stack.pop()
                        remain = False
                        break
                    else:
                        stack.pop()
                        remain = True
                #how do i know if a survived checks??? do i push it back to stack 
                if remain:
                    stack.append(a)
        return stack
        
                        
            
        