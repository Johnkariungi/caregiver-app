import matplotlib.pyplot as plt
import numpy as np
from scipy import signal
# scipy.io.loadmat used for mat files
# scipy.io.wavfile.read and scipy.io.wavfile.write load audio files where sound is sampled, sample rate 44.1kHz i.e 44100 sample (integers) for every second of sound
# scipy.signal signal processing e.g convolution - convloution of neuro-networks, example below, use convolve2d for 2D images that are blk and white
'''
plt.figure()
plt.imshow(image_new)
plt.gray()
plt.title('Filtered image')
plt.show() '''

# founter transform, filtering functions (signal processing) that take an input signal i.e audio effects
# converts a signal from a time domain into a frequency domain, the components of the frequency signal
# create a signwave with multiple frequencies, a periodic wave with multiple frequency wave lines
x = np.linspace(0, 100, 10000)
y = np.sin(x) + np.sin(3*x) + np.sin(5*x)
#plt.plot(y)
#plt.show()

# using the Fast Fourier transform
# fft gives a signal with complex numbers
Y = np.fft.fft(y)
# find the magnitude before ploting, zoom in to see the spikes
plt.plot(np.abs(Y))
#plt.show()
# calculate what frequency these represent - the original frequencies
print(2*np.pi*16/100)
print(2*np.pi*48/100)
print(2*np.pi*80/100)

