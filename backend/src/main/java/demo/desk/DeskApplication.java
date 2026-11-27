package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Air handling trend export","Building data team","Building controls","Requested","DATA-17",LocalDate.now().plusDays(2),"Check whether fan speed and damper position are both included.",5));
  repo.insert("2",new DeskRecord.Input("Packaging line runtime history","Maintenance analyst","Industrial machine","Checking","DATA-18",LocalDate.now().plusDays(6),"Compare timestamps with the agreed Monday-to-Friday window.",8));
  repo.insert("3",new DeskRecord.Input("Workshop compressor readings","Workshop reviewer","Workshop assets","Accepted","DATA-19",LocalDate.now().plusDays(10),"All requested fields were checked with units and sampling period confirmed.",4));
  repo.insert("4",new DeskRecord.Input("Heating controller setpoints","Building data team","Building controls","Requested","DATA-21",LocalDate.now().plusDays(14),"Ask for the setpoint history rather than the current setting only.",6));
  repo.insert("5",new DeskRecord.Input("Conveyor stop log","Maintenance analyst","Industrial machine","Checking","DATA-22",LocalDate.now().plusDays(18),"Check whether the log includes time zone information.",7));
  repo.insert("6",new DeskRecord.Input("Drying cabinet temperature series","Workshop reviewer","Workshop assets","Accepted","DATA-23",LocalDate.now().plusDays(22),"Validated start and end dates and noted the spare sensor is out of scope.",5));
  }};
 }
}
