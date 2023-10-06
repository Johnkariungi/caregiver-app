def findMissingPair(num):
    if num % 2 == 0: # even
        return "is even" # computer sci - array starts at 0, [0, 1, 2] -- even number starts at 2, expect pair on the right
    else:
        return "is odd" # pair should be on the right, if I land on an odd # expect the pair to be on the left

def binarySearchIterative(arr, l, r, num):
    while l <= r:
        mid = (1 + (r - l) // 2)
        # 
        if num % 2 == 0: # even
            return f"{num} is even and pair is {mid + 1}"
        else:
            # check left == pair
            return f"{num} is odd and pair is {mid - 1}"
        # if num is present at mid
        if arr[mid] == num:
            return mid # return index, if even expect pair on right, if odd expect pair on left
        elif arr[mid] < num: # num greater than mid, igonre left half
            l = mid + 1
        else: # num less than mid, ignore right half
            r = mid - 1
    # element not present
    return -1

def binarySearchRecursive(arr, l, r, num): # runtime log n, cut the dataset in 1/2 with each iteration
    # edge/test cases
    if not arr or len(arr) <= 1:
        return 1
    # base search
    if r >= 1:
        mid = (r + l) // 2
        # if element is at the middle itself
        if arr[mid] == num:
            return mid
        # if the element is smaller, it can only be persent in left subarray
        elif arr[mid] > num:
            return binarySearchRecursive(arr, l, mid-1, num)
        # element in right side of subarray
        else:
            return binarySearchRecursive(arr, mid + 1, r, num)
    # element not present in array
    else:
        return -1


if __name__=='__main__':
    arr = [ 1, 1, 4, 4, 10 ,10 ,11 ,11 ,13 ,15 ,15 ] 
    for i in arr:
        print(i,end=" ")
    num = 13

    arr_len = len(arr) - 1
    # function call
    result = binarySearchIterative(arr, 0, arr_len, num)

    # get index
    '''for index, g in enumerate(arr):
            if g == num:
                print(f"\n{g} at index {index}", end=" ") '''

    if result != -1:
        for index, g in enumerate(arr):
            if g == num and arr_len % 2 == 0: # if array len is even, maybe no missing pair
                print(f"\nelement {num} has a pair at index {index}",end=" ")
                if index % 2 == 0 and arr[index + 1] != num: # even, check right
                    print(f"element with missing pair is {num} & present at even index {index}")
                elif index % 2 == 1 and arr[index - 1] != num: # odd, check left
                    print(f"element with missing pair is {num} & present at odd index {index}")               
    else: # element doesn't exist
        print(f"\nelement {num} is not present in array")