package cz.upce.fei.nnptp.taskpulse.storage.csv;

import cz.upce.fei.nnptp.taskpulse.storage.StorageException;

final class WorkspaceCleanupException extends StorageException {
    WorkspaceCleanupException(String message, Throwable cause) {
        super(message, cause);
    }
}
