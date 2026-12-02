package com.integritylabs.attendsecure.util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.MultiFormatWriter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;


public class QRCodeGenerator {


    public static String generateQRCodeImage(String text)
            throws WriterException, IOException {


        int width = 300;
        int height = 300;


        BitMatrix bitMatrix =
                new MultiFormatWriter()
                        .encode(
                                text,
                                BarcodeFormat.QR_CODE,
                                width,
                                height
                        );


        BufferedImage image =
                MatrixToImageWriter.toBufferedImage(bitMatrix);


        ByteArrayOutputStream outputStream =
                new ByteArrayOutputStream();


        ImageIO.write(
                image,
                "png",
                outputStream
        );


        byte[] imageBytes =
                outputStream.toByteArray();


        return Base64.getEncoder()
                .encodeToString(imageBytes);
    }
}
