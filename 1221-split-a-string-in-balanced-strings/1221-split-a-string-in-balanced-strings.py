class Solution:
    def balancedStringSplit(self, s: str) -> int:
        bal = 0
        cnt = 0
        for i in s:
            if i == 'R':
                bal += 1
            else :
                bal -= 1
            if bal == 0: cnt += 1
        return cnt