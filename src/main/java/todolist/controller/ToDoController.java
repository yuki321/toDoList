package todolist.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import todolist.exception.ToDoOperationException;
import todolist.common.Logger;
import jakarta.validation.Valid;
import todolist.entity.PasswordChange;
import todolist.entity.ToDo;
import todolist.entity.User;
import todolist.service.ToDoScenario;
import todolist.service.ToDoServiceIF;
import todolist.service.ToDoUpdateServiceIF;
import todolist.service.UserServiceIF;
import todolist.service.UserUpdateServiceIF;

@Controller
@RequestMapping("/")
public class ToDoController {

	@Autowired
	private ToDoServiceIF toDoService;
	
	@Autowired
	private ToDoUpdateServiceIF toDoUpdateService;
	
	@Autowired
	private ToDoScenario toDoScenario;
	
	@Autowired
	private UserServiceIF userService;
	
	@Autowired
	private UserUpdateServiceIF userUpdateService;
	
	private final String CLASS_NAME = this.getClass().getSimpleName();
	
	
	/**
	 * 全件取得
	 * @param UserDetails userDetails
	 * @param User user
	 * @param Model model
	 * @return String
	 */
	@GetMapping("/")
	public String getAllToDo(@AuthenticationPrincipal final UserDetails userDetails, 
			@ModelAttribute final User user,
			final Model model){
		
		Logger.log(CLASS_NAME, "getAllToDo: タスク全件取得");
		
		try {
			toDoScenario.getAllToDoData(userDetails, model);
			return "index";
			
		}catch(IllegalArgumentException e) {
			Logger.log(CLASS_NAME, e + " [Error] getAllToDo: タスク全件取得処理失敗");
			model.addAttribute("errorMessage", "タスク全件取得処理に失敗しました。時間をおいて再度お試しください。");

			return "index";
		}catch(ToDoOperationException e) {
			Logger.log(CLASS_NAME, e + " [Error] getAllToDo: タスク全件取得処理失敗");
			model.addAttribute("errorMessage", "タスク全件取得処理に失敗しました。時間をおいて再度お試しください。");

			return "index";
		}
		
	}
	
	
	/**
	 * タスク完了
	 * @param ToDo todo
	 * @param BindingResult bindingResult
	 * @param UserDetails userDetails
	 * @param Model model
	 * @return String
	 */
	@PostMapping("/complete")
	public String getTaskCompleted(
			@Valid @ModelAttribute("todoComplete") final ToDo todo, 
			final BindingResult bindingResult, 
			@AuthenticationPrincipal final UserDetails userDetails,
			final Model model
			) {
		
		Logger.log(CLASS_NAME, "getTaskCompleted: タスク完了処理開始");
				
		return toDoScenario.taskCompleted(todo, userDetails, model);
	}
	
	
	/**
	 * タスク完了の取り消し
	 * @param ToDo todo
	 * @param BindingResult bindingResult
	 * @param UserDetails userDetails
	 * @param Model model
	 * @return String
	 */
	@PostMapping("/undoTask")
	public String undoCompletedTask(
			@Valid @ModelAttribute("undoTask") final ToDo todo, 
			final BindingResult bindingResult, 
			@AuthenticationPrincipal final UserDetails userDetails,
			final Model model
			) {
		
		Logger.log(CLASS_NAME, "undoCompletedTask: タスク完了の取り消し処理開始");
		
		try {
			return toDoScenario.undoCompletedTask(todo, userDetails, model);
		}catch(IllegalArgumentException e) {
			Logger.log(CLASS_NAME, e + " [Error] undoCompletedTask: タスク完了の取り消し処理失敗");
			model.addAttribute("errorMessage", "タスク完了の取り消し処理に失敗しました。時間をおいて再度お試しください。");
			
			return "index";
		}catch(ToDoOperationException e) {
			Logger.log(CLASS_NAME, e + " [Error] undoCompletedTask: タスク完了の取り消し処理失敗");
			model.addAttribute("errorMessage", "タスク完了の取り消し処理に失敗しました。時間をおいて再度お試しください。");

			return "index";
		}
	}
	
	
	/**
	 * 編集ページへ遷移
	 * @param Long id
	 * @param Model model
	 * @return String
	 */
	@GetMapping("others/{id}")
	public String getOthers(@AuthenticationPrincipal final UserDetails userDetails, 
			@PathVariable final Long id, 
			final Model model){
		
		Logger.log(CLASS_NAME, "getOthers: ユーザー編集画面へ遷移");
		return toDoScenario.getOthers(userDetails, id, model);
	}
	
	
	/**
	 * パスワード変更画面へ遷移
	 * @param Long id
	 * @param Model model
	 * @param User user
	 * @return String
	 */
	@GetMapping("others/{id}/change-password-todo")
	public String changePasswordFromToDo(@PathVariable final Long id, 
			final Model model, 
			@ModelAttribute final User user) {
		
		Logger.log(CLASS_NAME, "changePasswordFromToDo: パスワード変更画面へ遷移");
		
		model.addAttribute("user", user);
		
		// changePasswordメソッドで利用
		model.addAttribute("passwordChange", new PasswordChange());
		return "changePasswordFromToDo";
	}
	
	
	/**
	 * パスワード変更処理
	 * @param user
	 * @param id
	 * @param userDetails
	 * @param passwordChange
	 * @param bindingResult
	 * @param model
	 * @return
	 */
	@PostMapping("others/{id}/change-password-todo")
	public String changePasswordFromToDo(
			final User user,
			@PathVariable final Long id, 
			@AuthenticationPrincipal final UserDetails userDetails,
			@Validated(PasswordChange.PasswordUpdate.class) 
			@ModelAttribute final PasswordChange passwordChange,
			final BindingResult bindingResult,
			final Model model
			) {
		
		Logger.log(CLASS_NAME, "changePasswordFromToDo: パスワード変更処理開始");
		
		try {
			return toDoScenario.changePasswordFromToDo(user, passwordChange, bindingResult, model);
		}catch(IllegalArgumentException e) {
			Logger.log(CLASS_NAME, e + " [Error] changePasswordFromToDo: 対象ユーザーが存在しません");
			model.addAttribute("errorMessage", "対象ユーザーが存在しないため、パスワードを変更できません。");
			
			return "changePasswordFromToDo";
		}catch(DataAccessException e) {
			Logger.log(CLASS_NAME, e + " [Error] changePasswordFromToDo: パスワード変更処理失敗");
			model.addAttribute("errorMessage", "システムエラーが発生しました。時間をおいて再度お試しください。");
			
			return "changePasswordFromToDo";
		}
		
	}
	
	
	/**
	 * ユーザーアカウント削除
	 * ※画面のGetmappingがToDoControllerに実装
	 * されているため、UserControllerではなく、こちらに実装
	 * @param Long id
	 * @return String
	 */
	@PostMapping("/others/{id}/deleteAccount")
    public String deleteUserAccount(@PathVariable("id") final Long id) {

		Logger.log(CLASS_NAME, "deleteUserAccount: ユーザーアカウント削除処理開始");
		try {
            userUpdateService.deleteUser(id);
            return "redirect:/login";
        } catch (IllegalArgumentException e) {
        	Logger.log(CLASS_NAME, e + " [Error] deleteUserAccount: ユーザーアカウント削除処理失敗");
        	throw new IllegalArgumentException("ユーザーアカウント削除処理に失敗しました。", e);
        }catch(DataAccessException e) {
			Logger.log(CLASS_NAME, e + " [Error] deleteUserAccount: ユーザーアカウント削除処理失敗");
			throw new ToDoOperationException("ユーザーアカウント削除処理に失敗しました。", e);
		}
    }
	

	/**
	 * タスク作成
	 * @param ToDo todo
	 * @param BindingResult bindingResult
	 * @param UserDetails userDetails
	 * @param Model model
	 * @return String
	 */
	@PostMapping("/")
	public String createToDo(@Validated @ModelAttribute("todoCreate") final ToDo todo,
			final BindingResult bindingResult,
			@AuthenticationPrincipal final UserDetails userDetails,
			final Model model) {
		
		Logger.log(CLASS_NAME, "createToDo: タスク作成処理開始");
		
		try {
			return toDoScenario.createToDo(todo, bindingResult, userDetails, model);			
		}catch(IllegalArgumentException e) {
			Logger.log(CLASS_NAME, e + " [Error] createToDo: タスク作成処理失敗");
			model.addAttribute("errorMessage", "タスク作成処理に失敗しました。時間をおいて再度お試しください。");

			return "/index";
		}catch(ToDoOperationException e) {
			Logger.log(CLASS_NAME, e + " [Error] createToDo: タスク作成処理失敗");
			model.addAttribute("errorMessage", "タスク作成処理に失敗しました。時間をおいて再度お試しください。");
			
			return "/index";
		}
				
	}
	

	/**
	 * タスク編集
	 * @param ToDo todo
	 * @param BindingResult bindingResult
	 * @param UserDetails userDetails
	 * @param Model model
	 * @return
	 */
	@PostMapping("/edit")
	public String editToDo(
			@Valid @ModelAttribute("todoForm") final ToDo todo, 
			final BindingResult bindingResult, 
			@AuthenticationPrincipal final UserDetails userDetails,
			final Model model
			) {
		
		Logger.log(CLASS_NAME, "editToDo: タスク編集処理開始");
		
		try {
			return toDoScenario.editToDo(todo, userDetails, model);
		}catch(IllegalArgumentException e) {
			Logger.log(CLASS_NAME, e + " [Error] editToDo: タスク編集処理失敗");
			model.addAttribute("errorMessage", "タスク編集処理に失敗しました。時間をおいて再度お試しください。");
			
			return "index";
		}catch(ToDoOperationException e) {
			Logger.log(CLASS_NAME, e + " [Error] editToDo: タスク編集処理失敗");
			model.addAttribute("errorMessage", "タスク編集処理に失敗しました。時間をおいて再度お試しください。");
			
			return "index";
		}
		
	}
	
	
	/**
	 * タスク削除
	 * @param UserDetails userDetails
	 * @return
	 */
	@PostMapping("/delete")
	public String deleteToDo(@RequestParam final String id) {
		
		Logger.log(CLASS_NAME, "deleteToDo: タスク削除処理開始");
		try {
			toDoUpdateService.deleteRecord(Long.parseLong(id));
			return "redirect:/";
		}catch(IllegalArgumentException e) {
			Logger.log(CLASS_NAME, e + " [Error] deleteToDo: タスク削除処理失敗");
			throw new IllegalArgumentException("タスク削除処理に失敗しました。", e);
		}catch(ToDoOperationException e) {
			Logger.log(CLASS_NAME, e + " [Error] deleteToDo: タスク削除処理失敗");
			throw new ToDoOperationException("タスク削除処理に失敗しました。", e);
		}
		
	}

	
}
