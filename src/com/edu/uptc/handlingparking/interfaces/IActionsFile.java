package com.edu.uptc.handlingparking.interfaces;

import com.edu.uptc.handlingparking.enums.ETypeFile;

public interface IActionsFile {
	public void loadFile(ETypeFile eTypeFile);
	public void dumpFile(ETypeFile eTypeFile);
}
