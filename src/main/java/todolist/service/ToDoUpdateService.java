package todolist.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import todolist.exception.ToDoOperationException;
import todolist.common.Logger;
import todolist.entity.ToDo;
import todolist.repository.ToDoRepositoryIF;

@Service
@Transactional
public class ToDoUpdateService implements ToDoUpdateServiceIF {
	
	@Autowired
	private ToDoRepositoryIF toDoRepository;
		

	ToDo toDo = new ToDo();
	
	/**
	 * タスク完了
	 * @param ToDo todo
	 * @return boolean result
	 * @throws DataAccessException
	 */
	@Override
	public boolean completeTask(final ToDo todo) throws DataAccessException {
		Logger.log(this.getClass().getSimpleName(), "completeTask: タスク完了処理");
		
		try {
			return toDoRepository.completeTask(todo) > 0;
		}catch(DataAccessException e) {
			Logger.log(this.getClass().getSimpleName(), "[Error] completeTask: タスク完了処理失敗");
			throw new ToDoOperationException("タスク完了処理に失敗しました。", e);
		}
	}
	

	/**
	 * タスク完了の取り消し
	 * @param ToDo todo
	 * @return boolean result
	 * @throws DataAccessException
	 */
	@Override
	public boolean undoCompletedTask(final ToDo todo) throws DataAccessException {
		Logger.log(this.getClass().getSimpleName(), "undoCompletedTask: タスク完了取消処理");
		
		try {
			return toDoRepository.undoCompletedTask(todo) > 0;			
		}catch(DataAccessException e) {
			Logger.log(this.getClass().getSimpleName(), "[Error] undoCompletedTask: タスク完了取消処理失敗");
			throw new ToDoOperationException("タスク完了取消処理に失敗しました。", e);
		}
	}
	
	
	/**
	 * ToDo作成
	 * @param ToDo todo
	 * @return boolean result
	 */
	@Override
	public boolean insertRecord(final ToDo todo) {
		Logger.log(this.getClass().getSimpleName(), "insertRecord: ToDo作成処理");
		
		try {
			return toDoRepository.insertRecord(todo) > 0;
		}catch(DataAccessException e) {
			Logger.log(this.getClass().getSimpleName(), "[Error] insertRecord: ToDo作成処理失敗");
			throw new ToDoOperationException("ToDo作成処理に失敗しました。", e);
		}
	}
	

	/**
	 * タスク編集
	 * @param ToDo todo
	 * @return boolean result
	 * @throws DataAccessException
	 */
	@Override
	public boolean updateRecord(final ToDo todo) {
		Logger.log(this.getClass().getSimpleName(), "updateRecord: ToDo編集処理");
		
		try {
			return toDoRepository.updateRecord(todo) > 0;
		}catch(DataAccessException e) {
			Logger.log(this.getClass().getSimpleName(), "[Error] updateRecord: ToDo編集処理失敗");
			throw new ToDoOperationException("ToDo編集処理に失敗しました。", e);
		}
		
		
	}
	
	/**
	 * タスク削除
	 * @param Long id
	 * @return boolean result
	 * @throws DataAccessException
	 */
	@Override
	public boolean deleteRecord(final Long id) {
		Logger.log(this.getClass().getSimpleName(), "deleteRecord: ToDo削除処理");
		
		try {
			return toDoRepository.deleteRecord(id) > 0;
		}catch(DataAccessException e) {
			Logger.log(this.getClass().getSimpleName(), "[Error] deleteRecord: ToDo削除処理失敗");
			throw new ToDoOperationException("ToDo削除処理に失敗しました。", e);
		}
	}
		
	
}
