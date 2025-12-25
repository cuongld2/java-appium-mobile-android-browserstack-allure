
package com.reporting.AWS;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.SdkClientException;
import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.transfer.MultipleFileUpload;
import com.amazonaws.services.s3.transfer.TransferManager;
import com.amazonaws.services.s3.transfer.TransferManagerBuilder;
import io.qameta.allure.Link;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;

import java.io.File;

@Slf4j
public class UploadReport {

    @Link("")
    @Test
    public void UploadToS3() throws Exception {
        String bucketName = "";
        String keyName = "Reports";
        String filePath = "build/reports/allure-report";

        try {
            BasicAWSCredentials awsCreds = new BasicAWSCredentials("/", "/");
            AmazonS3 s3Client = AmazonS3ClientBuilder.standard()
                    .withRegion(Regions.AP_SOUTHEAST_2)
                    .withCredentials(new AWSStaticCredentialsProvider(awsCreds))
                    .build();
            s3Client.deleteObject(bucketName, keyName);

            TransferManager tm = TransferManagerBuilder.standard()
                    .withS3Client(s3Client)
                    .build();

            MultipleFileUpload upload = tm.uploadDirectory(bucketName, keyName, new File(filePath), true);
            log.info("Object upload started");

            upload.waitForCompletion();
            log.info("Object upload complete");
        } catch (AmazonServiceException e) {
            log.error("Amazon Service Exception", e);
        } catch (SdkClientException e) {
            log.error("SDK client Exception", e);
        }
    }
}
