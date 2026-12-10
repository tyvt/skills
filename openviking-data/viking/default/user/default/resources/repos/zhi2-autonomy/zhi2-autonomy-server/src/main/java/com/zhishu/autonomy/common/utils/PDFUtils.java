package com.zhishu.autonomy.common.utils;

import com.itextpdf.text.Document;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.tool.xml.XMLWorkerHelper;
import com.zhishu.autonomy.common.config.AsianFontProvider;
import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

/**
 * @author zs
 */
@Slf4j
public class PDFUtils {
    /**
     * ByteArrayOutputStream pdf文件流
     * @param htmlContent 通过freemarker生成的html
     * @return
     * @throws Exception
     */
    public static ByteArrayOutputStream htmlToPdf(String htmlContent) throws Exception {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Document document = new Document();
        PdfWriter pdfWriter = PdfWriter.getInstance(document, output);
        document.open();
        XMLWorkerHelper.getInstance().parseXHtml(pdfWriter,document,new ByteArrayInputStream(htmlContent.getBytes(StandardCharsets.UTF_8)),null, StandardCharsets.UTF_8,new AsianFontProvider());
        document.close();
        return output;
    }
 
    /**
     * 写入到文件
     * @param htmlContent 通过freemarker生成的html
     * @param filePath 要写入的pdf文件地址
     * @throws Exception
     */
    public static void htmlToPdf(String htmlContent, String filePath) throws Exception {
        Document document = new Document();
        PdfWriter pdfWriter = PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();
        XMLWorkerHelper.getInstance().parseXHtml(pdfWriter,document,new ByteArrayInputStream(htmlContent.getBytes(StandardCharsets.UTF_8)),null, StandardCharsets.UTF_8,new AsianFontProvider());
        document.close();
    }

    /**
     * 写入到数据流
     * @param htmlContent 通过freemarker生成的html
     * @param outputStream 要写入的pdf文件地址
     * @throws Exception
     */
    public static void htmlToPdf(String htmlContent, ByteArrayOutputStream outputStream) throws Exception {
        Document document = new Document();
        PdfWriter pdfWriter = PdfWriter.getInstance(document, outputStream);
        document.open();
        XMLWorkerHelper.getInstance().parseXHtml(pdfWriter,document,new ByteArrayInputStream(htmlContent.getBytes(StandardCharsets.UTF_8)),null, StandardCharsets.UTF_8,new AsianFontProvider());
        document.close();
    }
}