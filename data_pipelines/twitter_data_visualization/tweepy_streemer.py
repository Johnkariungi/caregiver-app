from tweepy import API
from tweepy import Cursor
from tweepy.streaming import StreamListener
from tweepy import OAuthHandler
from tweepy import Stream

# local file
import twitter_credentials

# # # # Twitter Client # # # #
class TwitterClient():
    def __init__(self):
        # authenticate to the twitter api
        self.auth = TwitterAuthenticator().authenticate_twitter_app()
        # from tweepy
        self.twitter_client = API(self.auth)

    # function that will allow us to get certain no. tweets
    def get_user_timeline_tweets(self, num_tweets): # pass a no. of tweets
        tweets = [] # empty list
        for tweet in Cursor(self.twitter_client.user_timeline).items(num_tweets):
            tweets.append(tweet)         
        return tweets # the tweets list
        
# # # # Twitter Authenticator # # # #
class TwitterAuthenticator():

    def authenticate_twitter_app(self):
        auth = OAuthHandler(twitter_credentials.CONSUMER_KEY, twitter_credentials.CONSUMER_SECRET)
        auth.set_access_token(twitter_credentials.ACCESS_TOKEN, twitter_credentials.ACCESS_TOKEN_SECRET)
        return auth

# # # # Twitter Streamer # # # #
class TwitterStreamer():
    """
        Class for streaming and processing live tweets
    """
    # constructor for authentication
    def __init__(self):
        self.twitter_authenticator = TwitterAuthenticator()

    def stream_tweets(self, fetched_tweets_filename, hash_tag_list):
        # This handles Twitter authentication and the connection to the Twitter Streaming API.
        listener = TwitterListener(fetched_tweets_filename)
        auth = self.twitter_authenticator.authenticate_twitter_app()
        stream = Stream(auth, listener)

        # This line filter Twitter Streams to capture data by the keywords:
        stream.filter(track=hash_tag_list)

# # # # Twitter Stream Listener # # # #
class TwitterListener(StreamListener):
    """
        This is a basic listener class that prints recieved tweets to stdout and to json file.
    """
    # create constructor
    def __init__(self, fetched_tweets_filename):
        self.fetched_tweets_filename = fetched_tweets_filename

    def on_data(self, data):
        try:
            print(data)
            # write to file
            with open(self.fetched_tweets_filename, 'a') as tf:
                tf.write(data)
            return True
        except BaseException as e:
            print("Error on_data: %s" % str(e))
        return True

    def on_error(self, status):
        # rates limits for streaming data
        if status == 420:
            return False # kill if reached the limit 
        print(status)

if __name__=="__main__":

    hash_tag_list = ['donald trump', 'hillary clinton', 'barack obama', 'bernie sanders', 'elon musk']
    fetched_tweets_filename = "tweets.txt"

    twitter_client = TwitterClient()
    print(twitter_client.get_user_timeline_tweets(1))

 #   tweeter_streamer = TwitterStreamer()
 #   tweeter_streamer.stream_tweets(fetched_tweets_filename, hash_tag_list)