def maxSumContiguousSubarray(arr):
        # handle base cases first
    if not arr or len(arr) == 0: return -1 # null or len 0 throw null exception
    if len(arr) == 1: return arr[0]  # only 1 element return
        # initialize
    max = sum = 0

    for i in range(0, len(arr)): # start array at 0 to avoid max overflow
        sum += arr[i] # add up the elements

        if sum < 0: # all elements
            sum = 0
        elif max < sum:
            max = sum
    return max # int

if __name__=='__main__':
    arr = -2, -3, 4, -1, -2, 1, 5, -3
    for i in arr:
        print(i, end=" ")
    print(f"\nmax sum is { maxSumContiguousSubarray(arr) }")
