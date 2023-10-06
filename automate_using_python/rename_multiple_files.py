import os

def main():
    i = 1 # start at 1
    for filename in os.listdir('/Users/admin/Projects/automate_using_python/destinations/'):
        # file name change to    
        dst = 'destination_' + str(i) + '.jpg'
        src = '/Users/admin/Projects/automate_using_python/destinations/' + filename
        # destination folder + new file name
        dst = '/Users/admin/Projects/automate_using_python/renamed/' + dst
        # rename function
        os.rename(src, dst)
        i += 1

if __name__=='__main__':
    # call main function
    main()