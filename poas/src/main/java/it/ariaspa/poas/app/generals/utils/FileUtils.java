package it.ariaspa.poas.app.generals.utils;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Collection;
import java.util.Iterator;

import org.apache.commons.compress.archivers.ArchiveOutputStream;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.utils.IOUtils;

public class FileUtils {
	public static void createFileZip(Collection<File> listDirectorySource, File directoryDestination, String fileNameDestination) throws Exception {
		BufferedInputStream bufferedInputStream = null;
		
		try {
			if (!directoryDestination.exists()) org.apache.commons.io.FileUtils.forceMkdir(directoryDestination);
			File fileDestination = new File(directoryDestination.getAbsolutePath() + File.separator + fileNameDestination);
			
			ArchiveOutputStream archiveOutputStream = null;
			try {
				archiveOutputStream = new ArchiveStreamFactory().createArchiveOutputStream(ArchiveStreamFactory.ZIP, new FileOutputStream(fileDestination));
				
				if (!listDirectorySource.isEmpty()) {
					Iterator<File> itDirectorySource = listDirectorySource.iterator();
					
					while (itDirectorySource.hasNext()) {
						File directorySource = itDirectorySource.next();
						
						if (directorySource.isDirectory()) {
							Collection<File> files = org.apache.commons.io.FileUtils.listFiles(directorySource, null, false);
							for (File file : files) {
								ZipArchiveEntry zipArchiveEntry = new ZipArchiveEntry(file.getName());
								archiveOutputStream.putArchiveEntry(zipArchiveEntry);
								
								bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
								IOUtils.copy(bufferedInputStream, archiveOutputStream);
								
								archiveOutputStream.closeArchiveEntry();
					        }
						}
					}
				}
			} catch (Exception exception) {
				throw exception;
			} finally {
				if (archiveOutputStream != null) {
					archiveOutputStream.finish();
					archiveOutputStream.flush();
					archiveOutputStream.close();
				}
			}
		} catch (Exception exception) {
			throw exception;
		} finally {
			if (bufferedInputStream != null) bufferedInputStream.close();
		}
	}
	
	public static void createFileZip(File directorySource, File directoryDestination, String fileNameDestination) throws Exception {
		BufferedInputStream bufferedInputStream = null;
		
		try {
			if (!directoryDestination.exists()) org.apache.commons.io.FileUtils.forceMkdir(directoryDestination);
			File fileDestination = new File(directoryDestination.getAbsolutePath() + File.separator + fileNameDestination);
			
			ArchiveOutputStream archiveOutputStream = null;
			try {
				archiveOutputStream = new ArchiveStreamFactory().createArchiveOutputStream(ArchiveStreamFactory.ZIP, new FileOutputStream(fileDestination));
				
				if (directorySource.isDirectory()) {
					Collection<File> files = org.apache.commons.io.FileUtils.listFiles(directorySource, null, false);
					for (File file :files) {
						ZipArchiveEntry zipArchiveEntry = new ZipArchiveEntry(file.getName());
						archiveOutputStream.putArchiveEntry(zipArchiveEntry);
						
						bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
						IOUtils.copy(bufferedInputStream, archiveOutputStream);
						
						archiveOutputStream.closeArchiveEntry();
			        }
				}
			} catch (Exception exception) {
				throw exception;
			} finally {
				if (archiveOutputStream != null) {
					archiveOutputStream.finish();
					archiveOutputStream.flush();
					archiveOutputStream.close();
				}
			}
		} catch (Exception exception) {
			throw exception;
		} finally {
			if (bufferedInputStream != null) bufferedInputStream.close();
		}
	}
}