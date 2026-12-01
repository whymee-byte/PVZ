package pvz.logic.record;

import pvz.control.Level;
import pvz.control.exceptions.RecordException;
import pvz.view.Messages;
import pvz.control.Level;

import java.io.File;
import java.util.Scanner;
import java.io.FileWriter;

public class FileRecordsManager implements RecordsManager {
	
	private static final String ARCHIVO = "record.txt";
	
	@Override
	public int getRecord(Level level) throws RecordException {	
		Scanner scanner;
		try {
			scanner = new Scanner(new File(ARCHIVO));
		} catch (Exception e) {
			throw new RecordException(Messages.RECORD_FILE_NOT_FOUND.formatted(ARCHIVO));
		}
		
		try {
			int resultado = 0; int i = 1;
			while (scanner.hasNextLine()) {
				String[] partes;
				try {
				String line = scanner.nextLine();
				partes = line.split(":");
				} catch (Exception e) {
					scanner.close();
					throw new RecordException(Messages.RECORD_FILE_NOT_READABLE.formatted(ARCHIVO));
				}
				
				try {
					if(Level.valueOfIgnoreCase(partes[0]) == null) throw new RecordException(Messages.RECORD_FILE_CORRUPTED.formatted(ARCHIVO, i));
					if (Integer.parseInt(partes[1]) < 0) throw new RecordException(Messages.RECORD_FILE_CORRUPTED.formatted(ARCHIVO, i));
				} catch (Exception e) {
					scanner.close();
					throw new RecordException(Messages.RECORD_FILE_CORRUPTED.formatted(ARCHIVO, i));
				}
				
				
				if (partes[0].equals(level.name())) {
					resultado = Integer.parseInt(partes[1]);
				}
				i++;
			}
			
			scanner.close();
			return resultado;
		} catch (Exception e) {
			throw e;
		}
	}

	@Override
	public void saveRecord(Level level, int record) throws RecordException {
		Scanner scanner;
		try {
			scanner = new Scanner(new File(ARCHIVO));
		} catch (Exception e) {
			throw new RecordException(Messages.RECORD_FILE_NOT_FOUND.formatted(ARCHIVO));
		}
		try {
			String archivo = level.name() + ":" + record + "\n";
			
			while(scanner.hasNextLine()) {
				String line = scanner.nextLine();
				String[] partes = line.split(":");
				
				if (!partes[0].equals(level.name())) {
					archivo += line + "\n";
				}
			}
			
			scanner.close();
			
			FileWriter writer = new FileWriter(ARCHIVO);
			writer.write(archivo);
			writer.close();
			
		} catch (Exception e) {
			throw new RecordException(Messages.RECORD_FILE_NOT_WRITABLE.formatted(ARCHIVO));
		}
	}
}