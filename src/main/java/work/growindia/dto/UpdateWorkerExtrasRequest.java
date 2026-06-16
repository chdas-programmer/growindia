package work.growindia.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UpdateWorkerExtrasRequest {

    private List<String> experience;
    private List<String> fications;
    private List<String> workProofs;
    private List<String> referencesContacts;


}
