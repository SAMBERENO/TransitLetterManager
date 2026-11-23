package com.example.listmanagmentapp.service;

import com.example.listmanagmentapp.support.GenericMultipleBarcodeReader;
import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;
import org.springframework.stereotype.Service;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
public class ZXingCodeReader {

    GenericMultipleBarcodeReader genericMultipleBarcodeReader = new GenericMultipleBarcodeReader(new MultiFormatReader());
    private final ImagePreProcessing imagePreProcessing;
    private final PDFHandler pdfHandler;

    public ZXingCodeReader(ImagePreProcessing imagePreProcessing) {
        this.imagePreProcessing = imagePreProcessing;
        this.pdfHandler = new PDFHandler();
    }

    public List<Result[]> decodeImage() {
        try {
            boolean wadliwyPDF = false;
            int nrPozycji = 0;
            List<BufferedImage> bufferedImageList = imagePreProcessing.getBufferedImageList();
            List<Result[]> resultList = new ArrayList<>();
            Map<DecodeHintType, Object> hints = new EnumMap<>(DecodeHintType.class);
            hints.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
            hints.put(DecodeHintType.POSSIBLE_FORMATS, List.of(BarcodeFormat.CODE_39));
            for (BufferedImage bufferedImage : bufferedImageList) {
                try {
                    nrPozycji++;
                    BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(new BufferedImageLuminanceSource(bufferedImage)));
                    resultList.add(genericMultipleBarcodeReader.decodeMultiple(bitmap, hints));
                } catch (NotFoundException e) {
                    wadliwyPDF = true;
                    System.out.println("Nie można było odczytać pozycji nr: " + nrPozycji + "\n" + e.getMessage());
                }
            }
            if (wadliwyPDF)
                pdfHandler.moveFaultyPDF();
            else
                pdfHandler.removeUsedPDF();
            return resultList;
        } catch (Exception e) {
            System.out.println("decodeImage() exception: " + e.getMessage());
            return null;
        }
    }
}