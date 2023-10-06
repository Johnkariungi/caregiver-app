def subarraySum(arr, result):
    if not arr or len(arr) == 0: return -1
    if len(arr) == 0: return arr[0]
    max = sum = 0

    for i in range(0, len(arr)):
        for j in range(0, len(arr)):
            sum += arr[i]
            if sum < 0:
                return 0
            elif max < sum:
                max = sum           
            while sum < result and sum != result:
                if sum == result:
                    for i, x in enumerate(arr):          
                        ''' TODO: if sum not found and already greater before the end of array (1st loop), 
                            start decrementing from the begining(2nd loop). runtime O(2N), may go through the array twice
                        '''
                        print(f"\n sum of {result} == {x} found max {max} between sum {sum} indexes {i} and {j}" , end=" ")
    else:
        print(f"No subarray found :-( {result}")

    return arr
if __name__=='__main__':
    arr = 1, 4, 20, 3, 10, 5
    result = 33
    subarraySum(arr, result)
    
    
    