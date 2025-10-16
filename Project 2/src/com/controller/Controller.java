package com.controller;
import java.util.*;
import com.model.Question;
import com.model.Player;
import com.model.Response;
import com.service.QuestionService;
import com.service.PlayerService;
import com.service.ResponseService;

public class Controller {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuestionService service = new QuestionService();
        PlayerService playerService=new PlayerService();
        ResponseService responseService=new ResponseService();
        QuestionService qs = new QuestionService();
        PlayerService ps=new PlayerService();
        ResponseService rs=new ResponseService();
        while (true) {
            System.out.println("\n========= MINI QUIZ MENU =========");
            System.out.println("1. Add Question");
            System.out.println("2. View All Questions (without answer)");
            System.out.println("3. Update Question Text by ID");
            System.out.println("4. Delete Question by ID");
            System.out.println("5. Update Option A");
            System.out.println("6. Update Option B");
            System.out.println("7. Update Option C");
            System.out.println("8. Update Option D");
            System.out.println("9. Update Correct Answer");
            System.out.println("10. View All Correct Answers (with ID)");
            System.out.println("11. Add player");
            System.out.println("12. View all players with scores");
            System.out.println("13. Delete player by ID");
            System.out.println("14. View player score by name");
            System.out.println("15. Update player name by ID");
            System.out.println("16. Update Score by Player name");
            System.out.println("17. Insert Response");
            System.out.println("18. Update Response");
            System.out.println("19. View All Responses with Questions and Answers");
            System.out.println("20. View Your Responses by Name");
            System.out.println("21 Start Quiz");
            System.out.println("22. Exit");
            
            

            System.out.print("\nEnter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        System.out.println("Enter Question:");
                        String question = sc.nextLine();
                        System.out.println("Enter Option A:");
                        String a = sc.nextLine();
                        System.out.println("Enter Option B:");
                        String b = sc.nextLine();
                        System.out.println("Enter Option C:");
                        String c = sc.nextLine();
                        System.out.println("Enter Option D:");
                        String d = sc.nextLine();
                        System.out.println("Enter Correct Answer:");
                        String ans = sc.nextLine();

                        Question q = new Question(question, a, b, c, d, ans);
                        service.addQuestion(q);
                        System.out.println(" Question added successfully!");
                        break;

                    case 2:
                        List<Question> questions = service.viewAllQuestions();
                        for (Question que : questions) {
                            System.out.println("ID: " + que.getQuesId());
                            System.out.println("Question: " + que.getQuestion());
                            System.out.println("A: " + que.getOptionA());
                            System.out.println("B: " + que.getOptionB());
                            System.out.println("C: " + que.getOptionC());
                            System.out.println("D: " + que.getOptionD());
                            System.out.println("---------------------------");
                        }
                        break;

                    case 3:
                        System.out.print("Enter Question ID to update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter new Question text: ");
                        String newQ = sc.nextLine();
                        service.updateQuestionText(updateId, newQ);
                        System.out.println(" Question updated!");
                        break;

                    case 4:
                        System.out.print("Enter Question ID to delete: ");
                        int deleteId = sc.nextInt();
                        service.deleteQuestion(deleteId);
                        System.out.println(" Question deleted!");
                        break;

                    case 5:
                        System.out.print("Enter Question ID to update Option A: ");
                        int idA = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter new Option A: ");
                        String newA = sc.nextLine();
                        service.updateOptionA(idA, newA);
                        System.out.println(" Option A updated!");
                        break;

                    case 6:
                        System.out.print("Enter Question ID to update Option B: ");
                        int idB = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter new Option B: ");
                        String newB = sc.nextLine();
                        service.updateOptionB(idB, newB);
                        System.out.println(" Option B updated!");
                        break;

                    case 7:
                        System.out.print("Enter Question ID to update Option C: ");
                        int idC = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter new Option C: ");
                        String newC = sc.nextLine();
                        service.updateOptionC(idC, newC);
                        System.out.println(" Option C updated!");
                        break;

                    case 8:
                        System.out.print("Enter Question ID to update Option D: ");
                        int idD = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter new Option D: ");
                        String newD = sc.nextLine();
                        service.updateOptionD(idD, newD);
                        System.out.println(" Option D updated!");
                        break;

                    case 9:
                        System.out.print("Enter Question ID to update Correct Answer: ");
                        int idAns = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter new Correct Answer: ");
                        String newAns = sc.nextLine();
                        service.updateCorrectAnswer(idAns, newAns);
                        System.out.println(" Correct Answer updated!");
                        break;

                    case 10:
                        List<Question> answers = service.viewAllCorrectAnswers();
                        for (Question qans : answers) {
                            System.out.println("ID: " + qans.getQuesId() + ", Correct Answer: " + qans.getCorrectAns());
                        }
                        break;
                        
                    case 11:
                        System.out.println("Enter player name: ");
                        // to consume newline
                        String name = sc.nextLine();
                        playerService.addPlayer(new Player(name));
                        break;

                    case 12:
                        System.out.println("Player name with score:");
                        List<Player> players = playerService. getAllPlayers();
                        for (Player p : players) {
                            System.out.println(p.getPlayerName() + " - Score: " + p.getScore());
                        }
                        break;

                    case 13:
                        System.out.println("Enter player ID to delete:");
                        int delId = sc.nextInt();
                        playerService.deletePlayerById(delId);
                        break;

                    case 14:
                        System.out.println("Enter player name to view score:");
                        
                        String searchName = sc.nextLine();
                        int score = playerService.getScoreByName(searchName);
                        System.out.println("Score: " + score);
                        break;

                    case 15:
                        System.out.println("Enter player ID to update name:");
                        int upId = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter new name:");
                        String newName = sc.nextLine();
                        playerService.updatePlayerNameById(upId, newName);
                        break;

                    case 16:
                        System.out.println("Enter player name to update score:");
                        String pname = sc.nextLine();
                        System.out.println("Enter new score:");
                        int newScore = sc.nextInt();
                        playerService.updateScoreByName(pname, newScore);
                        break;
                        
                    case 17:
                        Response r = new Response();
                        System.out.print("Enter Player ID: ");
                        r.setPlayerId(sc.nextInt());
                        System.out.print("Enter Question ID: ");
                        r.setQuesId(sc.nextInt());
                        sc.nextLine(); // consume newline
                        System.out.print("Enter Answer Given: ");
                        r.setAnswerGiven(sc.nextLine());
                        responseService.insertResponse(r);
                        break;

                    case 18:
                        System.out.print("Enter Response ID to update: ");
                        int respId = sc.nextInt();
                        sc.nextLine(); // consume newline
                        System.out.print("Enter new answer: ");
                        String ans1 = sc.nextLine();
                        responseService.updateResponse(respId, ans1);
                        break;

                    case 19:
                        responseService.viewAllResponsesWithDetails();
                        break;

                    case 20:
                        System.out.print("Enter your name: ");
                        String name3 = sc.nextLine();
                        responseService.viewResponseByPlayerName(name3);
                        break;
                        
                    case 21:
                        System.out.print("Enter Player ID: ");
                        int pid = sc.nextInt();
                        Player player = ps.getPlayerById(pid);
                        if (player == null) {
                            System.out.println("No player found with ID: " + pid);
                            break;
                        }

                        System.out.println("Welcome " + player.getPlayerName() + "!");
                        while (true) {
                            System.out.println("Enter question number (or 0 to exit): ");
                            int qid = sc.nextInt();
                            if (qid == 0) {
                                break;
                            }

                            Question ques = qs.getQuestionById(qid);
                            if (ques == null) {
                                System.out.println("No question found with ID: " + qid);
                                continue;
                            }

                            // Show question
                            System.out.println("Q: " + ques.getQuestion());
                            System.out.println("A. " + ques.getOptionA());
                            System.out.println("B. " + ques.getOptionB());
                            System.out.println("C. " + ques.getOptionC());
                            System.out.println("D. " + ques.getOptionD());

                            System.out.print("Enter your answer: ");
                            String given = sc.next();

                            // Insert response
                            rs.insertResponse(pid, qid, given);

                            // Check correct or not
                            if (given.trim().equalsIgnoreCase(ques.getCorrectAns())) {
                                System.out.println("Correct Answer!");
                                ps.increaseScoreByPlayerId(pid); // +1 score
                            } else {
                                System.out.println("Wrong Answer! Correct was: " + ques.getCorrectAns());
                            }

                            System.out.println("------------------------------------------------");
                        }
                        break;



                    default:
                        System.out.println(" Invalid choice. Try again.");
                }

            } catch (Exception e) {
                System.out.println(" Error: " + e.getMessage());
            }
        }
    }
}
