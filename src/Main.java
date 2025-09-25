import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import entities.Booking;
import entities.Client;
import entities.HotelRoom;
import entities.ProcedureEntity;
import entities.ProcedureSchedule;
import entities.RoomProcedure;
import entities.Staff;
import implementations.BookingRepositoryImpl;
import implementations.ClientRepositoryImpl;
import implementations.HotelRoomRepositoryImpl;
import implementations.ProcedureRepositoryImpl;
import implementations.ProcedureScheduleRepositoryImpl;
import implementations.RoomProcedureRepositoryImpl;
import implementations.StaffRepositoryImpl;
import repositories.BookingRepository;
import repositories.ClientRepository;
import repositories.HotelRoomRepository;
import repositories.ProcedureRepository;
import repositories.ProcedureScheduleRepository;
import repositories.RoomProcedureRepository;
import repositories.StaffRepository;

public class Main {

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    private static final SimpleDateFormat timestampFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    
    private static ClientRepository clientService;
    private static StaffRepository staffService;
    private static ProcedureRepository procedureService;
    private static RoomProcedureRepository roomProcedureService;
    private static ProcedureScheduleRepository procedureScheduleService;
    private static HotelRoomRepository hotelRoomService;
    private static BookingRepository bookingService;
    
    public static void main(String[] args) {
        clientService = new ClientRepositoryImpl();
        staffService = new StaffRepositoryImpl();
        procedureService = new ProcedureRepositoryImpl();
        roomProcedureService = new RoomProcedureRepositoryImpl();
        procedureScheduleService = new ProcedureScheduleRepositoryImpl();
        hotelRoomService = new HotelRoomRepositoryImpl();
        bookingService = new BookingRepositoryImpl();
        
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("\nГлавное меню:");
                System.out.println("1. Client");
                System.out.println("2. Staff");
                System.out.println("3. Procedure");
                System.out.println("4. RoomProcedure");
                System.out.println("5. ProcedureSchedule");
                System.out.println("6. HotelRoom");
                System.out.println("7. Booking");
                System.out.println("8. Показать бронирования клиента");
                System.out.println("9. Показать расписание процедур клиента");
                System.out.println("10. Показать процедуры сотрудника");
                System.out.println("11. Показать процедуры в комнате");
                System.out.println("12. Показать процедуры по типу");
                System.out.println("0. Выход");
                System.out.print("Выберите опцию: ");
                int choice = readInt(scanner, 0, 12);

                if (choice == 0) break;

                switch (choice) {
                    case 1 -> handleEntityMenu(scanner, "Client", clientService);
                    case 2 -> handleEntityMenu(scanner, "Staff", staffService);
                    case 3 -> handleEntityMenu(scanner, "Procedure", procedureService);
                    case 4 -> handleEntityMenu(scanner, "RoomProcedure", roomProcedureService);
                    case 5 -> handleEntityMenu(scanner, "ProcedureSchedule", procedureScheduleService);
                    case 6 -> handleEntityMenu(scanner, "HotelRoom", hotelRoomService);
                    case 7 -> handleEntityMenu(scanner, "Booking", bookingService);
                    case 8 -> showClientBookings(scanner);
                    case 9 -> showClientProcedureSchedules(scanner);
                    case 10 -> showStaffProcedureSchedules(scanner);
                    case 11 -> showRoomProcedureSchedules(scanner);
                    case 12 -> showProcedureTypeSchedules(scanner);
                    default -> System.out.println("Неверная опция. Попробуйте снова.");
                }
            } catch (Exception e) {
                System.out.println("Неожиданная ошибка: " + e.getMessage());
            }
        }
        scanner.close();
        System.out.println("Программа завершена.");
    }

    private static int readInt(Scanner scanner, int min, int max) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.print("Значение должно быть от " + min + " до " + max + ". Попробуйте снова: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Введите целое число: ");
            }
        }
    }
    
    private static Date readDate(Scanner scanner, SimpleDateFormat format, String prompt) throws ParseException {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    return null;
                }
                return format.parse(input);
            } catch (ParseException e) {
                System.out.println("Неверный формат даты. Используйте " + format.toPattern() + ". Попробуйте снова.");
            }
        }
    }
    
    private static BigDecimal readBigDecimal(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    return null;
                }
                return new BigDecimal(input);
            } catch (NumberFormatException e) {
                System.out.println("Неверный формат числа. Попробуйте снова.");
            }
        }
    }
    
    private static void handleEntityMenu(Scanner scanner, String entityName, Object service) {
        while (true) {
            try {
                System.out.println("\nМеню для " + entityName + ":");
                System.out.println("1. Просмотреть все");
                System.out.println("2. Просмотреть по ID");
                System.out.println("3. Добавить");
                System.out.println("4. Обновить по ID");
                System.out.println("5. Удалить по ID");
                System.out.println("0. Назад");
                System.out.print("Выберите опцию: ");
                int choice = readInt(scanner, 0, 5);

                if (choice == 0) break;

                switch (choice) {
                    case 1 -> printAll(entityName, service);
                    case 2 -> printById(scanner, entityName, service);
                    case 3 -> addEntity(scanner, entityName, service);
                    case 4 -> updateEntity(scanner, entityName, service);
                    case 5 -> deleteById(scanner, entityName, service);
                    default -> System.out.println("Неверная опция. Попробуйте снова.");
                }
            } catch (Exception e) {
                System.out.println("Неожиданная ошибка в меню: " + e.getMessage());
            }
        }
    }
    
    private static void printAll(String entityName, Object service) {
        try {
            List<?> list = switch (entityName) {
                case "Client" -> clientService.findAll();
                case "Staff" -> staffService.findAll();
                case "Procedure" -> procedureService.findAll();
                case "RoomProcedure" -> roomProcedureService.findAll();
                case "ProcedureSchedule" -> procedureScheduleService.findAll();
                case "HotelRoom" -> hotelRoomService.findAll();
                case "Booking" -> bookingService.findAll();
                default -> null;
            };
            if (list != null) {
                if (list.isEmpty()) {
                    System.out.println("Нет записей для " + entityName + ".");
                } else {
                    for (Object obj : list) {
                        System.out.println(objToString(obj));
                    }
                }
            } else {
                System.out.println("Неизвестная сущность: " + entityName);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при просмотре записей: " + e.getMessage());
        }
    }
    
    private static void printById(Scanner scanner, String entityName, Object service) {
        try {
            System.out.print("Введите ID: ");
            int id = readInt(scanner, 1, Integer.MAX_VALUE);
            Object obj = switch (entityName) {
                case "Client" -> clientService.findById(id);
                case "Staff" -> staffService.findById(id);
                case "Procedure" -> procedureService.findById(id);
                case "RoomProcedure" -> roomProcedureService.findById(id);
                case "ProcedureSchedule" -> procedureScheduleService.findById(id);
                case "HotelRoom" -> hotelRoomService.findById(id);
                case "Booking" -> bookingService.findById(id);
                default -> null;
            };
            if (obj != null) {
                System.out.println(objToString(obj));
            } else {
                System.out.println("Запись с ID " + id + " не найдена.");
            }
        } catch (Exception e) {
            System.out.println("Ошибка при просмотре по ID: " + e.getMessage());
        }
    }
    
    private static void addEntity(Scanner scanner, String entityName, Object service) {
        try {
            switch (entityName) {
                case "Client" -> {
                    Client client = new Client();
                    System.out.print("Full Name: ");
                    client.setFullName(scanner.nextLine().trim());
                    client.setBirthDate(readDate(scanner, dateFormat, "Birth Date (yyyy-MM-dd, или Enter для null): "));
                    System.out.print("Phone: ");
                    client.setPhone(scanner.nextLine().trim());
                    System.out.print("Email: ");
                    client.setEmail(scanner.nextLine().trim());
                    clientService.save(client);
                    System.out.println("Клиент успешно добавлен.");
                }
                case "Staff" -> {
                    Staff staff = new Staff();
                    System.out.print("Full Name: ");
                    staff.setFullName(scanner.nextLine().trim());
                    System.out.print("Position: ");
                    staff.setPosition(scanner.nextLine().trim());
                    System.out.print("Phone: ");
                    staff.setPhone(scanner.nextLine().trim());
                    staffService.save(staff);
                    System.out.println("Сотрудник успешно добавлен.");
                }
                case "Procedure" -> {
                    ProcedureEntity proc = new ProcedureEntity();
                    System.out.print("Name: ");
                    proc.setName(scanner.nextLine().trim());
                    System.out.print("Duration: ");
                    proc.setDuration(readInt(scanner, 1, Integer.MAX_VALUE));
                    proc.setPrice(readBigDecimal(scanner, "Price: "));
                    procedureService.save(proc);
                    System.out.println("Процедура успешно добавлена.");
                }
                case "RoomProcedure" -> {
                    RoomProcedure room = new RoomProcedure();
                    System.out.print("Room Number: ");
                    room.setRoomNumber(scanner.nextLine().trim());
                    System.out.print("Capacity: ");
                    room.setCapacity(readInt(scanner, 1, Integer.MAX_VALUE));
                    roomProcedureService.save(room);
                    System.out.println("Комната для процедур успешно добавлена.");
                }
                case "ProcedureSchedule" -> {
                    ProcedureSchedule schedule = new ProcedureSchedule();
                    System.out.print("Procedure ID: ");
                    Integer procId = readInt(scanner, 1, Integer.MAX_VALUE);
                    schedule.setProcedure(procedureService.findById(procId));
                    System.out.print("Room ID: ");
                    Integer roomId = readInt(scanner, 1, Integer.MAX_VALUE);
                    schedule.setRoom(roomProcedureService.findById(roomId));
                    System.out.print("Staff ID: ");
                    Integer staffId = readInt(scanner, 1, Integer.MAX_VALUE);
                    schedule.setStaff(staffService.findById(staffId));
                    System.out.print("Client ID: ");
                    Integer clientId = readInt(scanner, 1, Integer.MAX_VALUE);
                    schedule.setClient(clientService.findById(clientId));
                    schedule.setDateTime(readDate(scanner, timestampFormat, "Date Time (yyyy-MM-dd HH:mm:ss): "));
                    procedureScheduleService.save(schedule);
                    System.out.println("Расписание процедур успешно добавлено.");
                }
                case "HotelRoom" -> {
                    HotelRoom hotelRoom = new HotelRoom();
                    System.out.print("Room Number: ");
                    hotelRoom.setRoomNumber(scanner.nextLine().trim());
                    System.out.print("Capacity: ");
                    hotelRoom.setCapacity(readInt(scanner, 1, Integer.MAX_VALUE));
                    hotelRoomService.save(hotelRoom);
                    System.out.println("Номер отеля успешно добавлен.");
                }
                case "Booking" -> {
                    Booking booking = new Booking();
                    System.out.print("Client ID: ");
                    Integer clientId = readInt(scanner, 1, Integer.MAX_VALUE);
                    booking.setClient(clientService.findById(clientId));
                    System.out.print("HotelRoom ID: ");
                    Integer hotelRoomId = readInt(scanner, 1, Integer.MAX_VALUE);
                    booking.setHotelRoom(hotelRoomService.findById(hotelRoomId));
                    booking.setCheckIn(readDate(scanner, dateFormat, "Check In (yyyy-MM-dd): "));
                    booking.setCheckOut(readDate(scanner, dateFormat, "Check Out (yyyy-MM-dd): "));
                    bookingService.save(booking);
                    System.out.println("Бронирование успешно добавлено.");
                }
                default -> System.out.println("Неизвестная сущность: " + entityName);
            }
        } catch (Exception e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
        }
    }
    
    private static void updateEntity(Scanner scanner, String entityName, Object service) {
        try {
            System.out.print("Введите ID для обновления: ");
            int id = readInt(scanner, 1, Integer.MAX_VALUE);
            switch (entityName) {
                case "Client" -> {
                    Client client = clientService.findById(id);
                    if (client == null) {
                        System.out.println("Клиент с ID " + id + " не найден.");
                        return;
                    }
                    System.out.print("New Full Name (" + client.getFullName() + ", Enter для пропуска): ");
                    String input = scanner.nextLine().trim();
                    if (!input.isEmpty()) client.setFullName(input);
                    System.out.print("New Birth Date (yyyy-MM-dd, current: " + (client.getBirthDate() != null ? dateFormat.format(client.getBirthDate()) : "null") + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) client.setBirthDate(dateFormat.parse(input));
                    System.out.print("New Phone (" + client.getPhone() + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) client.setPhone(input);
                    System.out.print("New Email (" + client.getEmail() + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) client.setEmail(input);
                    clientService.update(client);
                    System.out.println("Клиент успешно обновлён.");
                }
                case "Staff" -> {
                    Staff staff = staffService.findById(id);
                    if (staff == null) {
                        System.out.println("Сотрудник с ID " + id + " не найден.");
                        return;
                    }
                    System.out.print("New Full Name (" + staff.getFullName() + ", Enter для пропуска): ");
                    String input = scanner.nextLine().trim();
                    if (!input.isEmpty()) staff.setFullName(input);
                    System.out.print("New Position (" + staff.getPosition() + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) staff.setPosition(input);
                    System.out.print("New Phone (" + staff.getPhone() + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) staff.setPhone(input);
                    staffService.update(staff);
                    System.out.println("Сотрудник успешно обновлён.");
                }
                case "Procedure" -> {
                    ProcedureEntity proc = procedureService.findById(id);
                    if (proc == null) {
                        System.out.println("Процедура с ID " + id + " не найдена.");
                        return;
                    }
                    System.out.print("New Name (" + proc.getName() + ", Enter для пропуска): ");
                    String input = scanner.nextLine().trim();
                    if (!input.isEmpty()) proc.setName(input);
                    System.out.print("New Duration (" + proc.getDuration() + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) proc.setDuration(Integer.parseInt(input));
                    System.out.print("New Price (" + proc.getPrice() + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) proc.setPrice(new BigDecimal(input));
                    procedureService.update(proc);
                    System.out.println("Процедура успешно обновлена.");
                }
                case "RoomProcedure" -> {
                    RoomProcedure room = roomProcedureService.findById(id);
                    if (room == null) {
                        System.out.println("Комната для процедур с ID " + id + " не найдена.");
                        return;
                    }
                    System.out.print("New Room Number (" + room.getRoomNumber() + ", Enter для пропуска): ");
                    String input = scanner.nextLine().trim();
                    if (!input.isEmpty()) room.setRoomNumber(input);
                    System.out.print("New Capacity (" + room.getCapacity() + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) room.setCapacity(Integer.parseInt(input));
                    roomProcedureService.update(room);
                    System.out.println("Комната для процедур успешно обновлена.");
                }
                case "ProcedureSchedule" -> {
                    ProcedureSchedule schedule = procedureScheduleService.findById(id);
                    if (schedule == null) {
                        System.out.println("Расписание процедур с ID " + id + " не найдено.");
                        return;
                    }
                    System.out.print("New Procedure ID (current: " + (schedule.getProcedure() != null ? schedule.getProcedure().getProcedureId() : "null") + ", Enter для пропуска): ");
                    String input = scanner.nextLine().trim();
                    if (!input.isEmpty()) schedule.setProcedure(procedureService.findById(Integer.parseInt(input)));
                    System.out.print("New Room ID (current: " + (schedule.getRoom() != null ? schedule.getRoom().getRoomId() : "null") + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) schedule.setRoom(roomProcedureService.findById(Integer.parseInt(input)));
                    System.out.print("New Staff ID (current: " + (schedule.getStaff() != null ? schedule.getStaff().getStaffId() : "null") + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) schedule.setStaff(staffService.findById(Integer.parseInt(input)));
                    System.out.print("New Client ID (current: " + (schedule.getClient() != null ? schedule.getClient().getClientId() : "null") + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) schedule.setClient(clientService.findById(Integer.parseInt(input)));
                    System.out.print("New Date Time (yyyy-MM-dd HH:mm:ss, current: " + (schedule.getDateTime() != null ? timestampFormat.format(schedule.getDateTime()) : "null") + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) schedule.setDateTime(timestampFormat.parse(input));
                    procedureScheduleService.update(schedule);
                    System.out.println("Расписание процедур успешно обновлено.");
                }
                case "HotelRoom" -> {
                    HotelRoom hotelRoom = hotelRoomService.findById(id);
                    if (hotelRoom == null) {
                        System.out.println("Номер отеля с ID " + id + " не найден.");
                        return;
                    }
                    System.out.print("New Room Number (" + hotelRoom.getRoomNumber() + ", Enter для пропуска): ");
                    String input = scanner.nextLine().trim();
                    if (!input.isEmpty()) hotelRoom.setRoomNumber(input);
                    System.out.print("New Capacity (" + hotelRoom.getCapacity() + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) hotelRoom.setCapacity(Integer.parseInt(input));
                    hotelRoomService.update(hotelRoom);
                    System.out.println("Номер отеля успешно обновлён.");
                }
                case "Booking" -> {
                    Booking booking = bookingService.findById(id);
                    if (booking == null) {
                        System.out.println("Бронирование с ID " + id + " не найдено.");
                        return;
                    }
                    System.out.print("New Client ID (current: " + (booking.getClient() != null ? booking.getClient().getClientId() : "null") + ", Enter для пропуска): ");
                    String input = scanner.nextLine().trim();
                    if (!input.isEmpty()) booking.setClient(clientService.findById(Integer.parseInt(input)));
                    System.out.print("New HotelRoom ID (current: " + (booking.getHotelRoom() != null ? booking.getHotelRoom().getHotelRoomId() : "null") + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) booking.setHotelRoom(hotelRoomService.findById(Integer.parseInt(input)));
                    System.out.print("New Check In (yyyy-MM-dd, current: " + (booking.getCheckIn() != null ? dateFormat.format(booking.getCheckIn()) : "null") + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) booking.setCheckIn(dateFormat.parse(input));
                    System.out.print("New Check Out (yyyy-MM-dd, current: " + (booking.getCheckOut() != null ? dateFormat.format(booking.getCheckOut()) : "null") + ", Enter для пропуска): ");
                    input = scanner.nextLine().trim();
                    if (!input.isEmpty()) booking.setCheckOut(dateFormat.parse(input));
                    bookingService.update(booking);
                    System.out.println("Бронирование успешно обновлено.");
                }
                default -> System.out.println("Неизвестная сущность: " + entityName);
            }
        } catch (ParseException e) {
            System.out.println("Ошибка формата: " + e.getMessage() + ". Попробуйте снова.");
        } catch (NumberFormatException e) {
            System.out.println("Неверный формат числа: " + e.getMessage() + ". Попробуйте снова.");
        } catch (Exception e) {
            System.out.println("Ошибка обновления: " + e.getMessage() + ". Попробуйте снова.");
        }
    }
    
    private static void deleteById(Scanner scanner, String entityName, Object service) {
        try {
            System.out.print("Введите ID для удаления: ");
            int id = readInt(scanner, 1, Integer.MAX_VALUE);
            switch (entityName) {
                case "Client" -> clientService.deleteById(id);
                case "Staff" -> staffService.deleteById(id);
                case "Procedure" -> procedureService.deleteById(id);
                case "RoomProcedure" -> roomProcedureService.deleteById(id);
                case "ProcedureSchedule" -> procedureScheduleService.deleteById(id);
                case "HotelRoom" -> hotelRoomService.deleteById(id);
                case "Booking" -> bookingService.deleteById(id);
                default -> {
                    System.out.println("Неизвестная сущность: " + entityName);
                    return;
                }
            }
            System.out.println("Запись с ID " + id + " успешно удалена.");
        } catch (Exception e) {
            System.out.println("Ошибка удаления: " + e.getMessage() + ". Попробуйте снова.");
        }
    }
    
    private static void showClientBookings(Scanner scanner) {
        try {
            System.out.print("Введите ID клиента: ");
            int clientId = readInt(scanner, 1, Integer.MAX_VALUE);
            Client client = clientService.findById(clientId);
            if (client == null) {
                System.out.println("Клиент с ID " + clientId + " не найден.");
                return;
            }
            List<Booking> bookings = bookingService.findAll().stream()
                    .filter(b -> b.getClient() != null && b.getClient().getClientId().equals(clientId))
                    .toList();
            if (bookings.isEmpty()) {
                System.out.println("У клиента с ID " + clientId + " нет бронирований.");
            } else {
                System.out.println("Бронирования клиента " + client.getFullName() + ":");
                for (Booking booking : bookings) {
                    System.out.println(objToString(booking));
                }
            }
        } catch (Exception e) {
            System.out.println("Ошибка при поиске бронирований: " + e.getMessage());
        }
    }
    
    private static void showClientProcedureSchedules(Scanner scanner) {
        try {
            System.out.print("Введите ID клиента: ");
            int clientId = readInt(scanner, 1, Integer.MAX_VALUE);
            Client client = clientService.findById(clientId);
            if (client == null) {
                System.out.println("Клиент с ID " + clientId + " не найден.");
                return;
            }
            List<ProcedureSchedule> schedules = procedureScheduleService.findAll().stream()
                    .filter(s -> s.getClient() != null && s.getClient().getClientId().equals(clientId))
                    .toList();
            if (schedules.isEmpty()) {
                System.out.println("У клиента с ID " + clientId + " нет процедур.");
            } else {
                System.out.println("Расписание процедур клиента " + client.getFullName() + ":");
                for (ProcedureSchedule schedule : schedules) {
                    System.out.println(objToString(schedule));
                }
            }
        } catch (Exception e) {
            System.out.println("Ошибка при поиске расписания процедур: " + e.getMessage());
        }
    }

    private static void showStaffProcedureSchedules(Scanner scanner) {
        try {
            System.out.print("Введите ID сотрудника: ");
            int staffId = readInt(scanner, 1, Integer.MAX_VALUE);
            Staff staff = staffService.findById(staffId);
            if (staff == null) {
                System.out.println("Сотрудник с ID " + staffId + " не найден.");
                return;
            }
            List<ProcedureSchedule> schedules = procedureScheduleService.findAll().stream()
                    .filter(s -> s.getStaff() != null && s.getStaff().getStaffId().equals(staffId))
                    .toList();
            if (schedules.isEmpty()) {
                System.out.println("У сотрудника с ID " + staffId + " нет процедур.");
            } else {
                System.out.println("Расписание процедур сотрудника " + staff.getFullName() + ":");
                for (ProcedureSchedule schedule : schedules) {
                    System.out.println(objToString(schedule));
                }
            }
        } catch (Exception e) {
            System.out.println("Ошибка при поиске расписания процедур: " + e.getMessage());
        }
    }

    private static void showRoomProcedureSchedules(Scanner scanner) {
        try {
            System.out.print("Введите ID комнаты: ");
            int roomId = readInt(scanner, 1, Integer.MAX_VALUE);
            RoomProcedure room = roomProcedureService.findById(roomId);
            if (room == null) {
                System.out.println("Комната с ID " + roomId + " не найдена.");
                return;
            }
            List<ProcedureSchedule> schedules = procedureScheduleService.findAll().stream()
                    .filter(s -> s.getRoom() != null && s.getRoom().getRoomId().equals(roomId))
                    .toList();
            if (schedules.isEmpty()) {
                System.out.println("В комнате с ID " + roomId + " нет процедур.");
            } else {
                System.out.println("Расписание процедур в комнате " + room.getRoomNumber() + ":");
                for (ProcedureSchedule schedule : schedules) {
                    System.out.println(objToString(schedule));
                }
            }
        } catch (Exception e) {
            System.out.println("Ошибка при поиске расписания процедур: " + e.getMessage());
        }
    }

    private static void showProcedureTypeSchedules(Scanner scanner) {
        try {
            System.out.print("Введите ID процедуры: ");
            int procedureId = readInt(scanner, 1, Integer.MAX_VALUE);
            ProcedureEntity procedure = procedureService.findById(procedureId);
            if (procedure == null) {
                System.out.println("Процедура с ID " + procedureId + " не найдена.");
                return;
            }
            List<ProcedureSchedule> schedules = procedureScheduleService.findAll().stream()
                    .filter(s -> s.getProcedure() != null && s.getProcedure().getProcedureId().equals(procedureId))
                    .toList();
            if (schedules.isEmpty()) {
                System.out.println("Для процедуры с ID " + procedureId + " нет расписания.");
            } else {
                System.out.println("Расписание для процедуры " + procedure.getName() + ":");
                for (ProcedureSchedule schedule : schedules) {
                    System.out.println(objToString(schedule));
                }
            }
        } catch (Exception e) {
            System.out.println("Ошибка при поиске расписания процедур: " + e.getMessage());
        }
    }
    
    private static String objToString(Object obj) {
        if (obj instanceof Client c) {
            return "Client [ID=" + c.getClientId() + ", Name=" + c.getFullName() + ", Birth=" + (c.getBirthDate() != null ? dateFormat.format(c.getBirthDate()) : "null") + ", Phone=" + c.getPhone() + ", Email=" + c.getEmail() + "]";
        } else if (obj instanceof Staff s) {
            return "Staff [ID=" + s.getStaffId() + ", Name=" + s.getFullName() + ", Position=" + s.getPosition() + ", Phone=" + s.getPhone() + "]";
        } else if (obj instanceof ProcedureEntity p) {
            return "Procedure [ID=" + p.getProcedureId() + ", Name=" + p.getName() + ", Duration=" + p.getDuration() + ", Price=" + p.getPrice() + "]";
        } else if (obj instanceof RoomProcedure r) {
            return "RoomProcedure [ID=" + r.getRoomId() + ", Number=" + r.getRoomNumber() + ", Capacity=" + r.getCapacity() + "]";
        } else if (obj instanceof ProcedureSchedule ps) {
            return "ProcedureSchedule [ID=" + ps.getScheduleId() + ", ProcID=" + (ps.getProcedure() != null ? ps.getProcedure().getProcedureId() : "null") + ", RoomID=" + (ps.getRoom() != null ? ps.getRoom().getRoomId() : "null") + 
                    ", StaffID=" + (ps.getStaff() != null ? ps.getStaff().getStaffId() : "null") + ", ClientID=" + (ps.getClient() != null ? ps.getClient().getClientId() : "null") + 
                    ", DateTime=" + (ps.getDateTime() != null ? timestampFormat.format(ps.getDateTime()) : "null") + "]";
        } else if (obj instanceof HotelRoom h) {
            return "HotelRoom [ID=" + h.getHotelRoomId() + ", Number=" + h.getRoomNumber() + ", Capacity=" + h.getCapacity() + "]";
        } else if (obj instanceof Booking b) {
            return "Booking [ID=" + b.getBookingId() + ", ClientID=" + (b.getClient() != null ? b.getClient().getClientId() : "null") + ", HotelRoomID=" + (b.getHotelRoom() != null ? b.getHotelRoom().getHotelRoomId() : "null") + 
                    ", CheckIn=" + (b.getCheckIn() != null ? dateFormat.format(b.getCheckIn()) : "null") + ", CheckOut=" + (b.getCheckOut() != null ? dateFormat.format(b.getCheckOut()) : "null") + "]";
        }
        return obj.toString();
    }
}
