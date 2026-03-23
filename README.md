# text-encoder-java
Simple File-Based Text encoder that implements file I/O to read encryption keys and write processed messages to output files. 

# Text Encoder/Decoder (Java)

A command-line Java application that encodes and decodes text using a custom substitution cipher.

## Features
- Encode messages using a cipher key file
- Decode messages using the same key
- File input/output support
- Input validation for cipher format

## How It Works
The program reads a cipher key file containing two lines:
- Original alphabet
- Encoded alphabet

Each character in the input message is mapped accordingly.

## Technologies
- Java
- File I/O (BufferedReader, PrintWriter)
