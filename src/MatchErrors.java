import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MatchErrors {

    public boolean existingError(String errorText)
    {
        List<String> list = Arrays.asList(
                "Call to BLP:TariffAssessment failed with statusCode *** OK. Message: BLP tariffAssessment failed due to client error. Body: [ErrorList(errorCode=E***_TECHNICAL_ERROR, errorText=Technical error occurred in TOL Request Processing)]. Url: https://***.az-eu.api.rabo.cloud/v*/TariffAssessmentSales. Can Retry: false",
                "Company list is empty in company Search Response from credit safe api.",
                "Ignore event: LegalStructureEventV* contains error CreditSafeAndKvkFailed for sub id ***",
                "Product is missing an end date for arrangementNumber [********].",
                "Could not find highest revenue company. This should never happen",
                "Call to BLP:TariffAssessment failed with statusCode *** INTERNAL_SERVER_ERROR. Message: No retries left! Last message: Call to BLP:TariffAssessment failed with statusCode *** INTERNAL_SERVER_ERROR. Message: BLP tariffAssessment failed due to server error. Body: An error occurred while processing the request. Please contact your Administrator.. Url: https://***.az-eu.api.rabo.cloud/v*/TariffAssessmentSales. Can Retry: true. Url: https://***.az-eu.api.rabo.cloud/v*/TariffAssessmentSales. Can Retry: false",
                "Error getting data from Credit Safe *** Bad Request: \"{\"messages\":[{\"type\":\"Information\",\"code\":\"ReportUnavailable\",\"text\":\"Report unavailable.\"}],\"correlationId\":\"***\"}\""
    );

        Pattern uuidPattern = Pattern.compile("[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}");
        Matcher matcher = uuidPattern.matcher(errorText);
        String masked = matcher.replaceAll("***").replaceAll("[0-9]", "*");
       // List<String> newList=new ArrayList<>();
       // for(int i = 0; i< list.size(); i++)
        //{
            //Matcher matcher = uuidPattern.matcher(list.get(i));
            //newList.add(matcher.replaceAll("***").replaceAll("[0-9]", "*"));
            //newList.add('"' + (matcher.replaceAll("***").replaceAll("[0-9]", "*")) + '"');
        //}

        System.out.println("my list: "+masked);
        if(list.contains(masked))
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public static void main(String args[])
    {
        MatchErrors m = new MatchErrors();
        System.out.println(m.existingError("Call to BLP:TariffAssessment failed with statusCode 500 INTERNAL_SERVER_ERROR. Message: No retries left! Last message: " +
                "Call to BLP:TariffAssessment failed with statusCode 500 INTERNAL_SERVER_ERROR. Message:" +
                " BLP tariffAssessment failed due to server error. Body: " +
                "An error occurred while processing the request. Please contact your Administrator.. " +
                "Url: https://0fd459cc-a2a5-41b4-9037-ef3115cbbbd8.az-eu.api.rabo.cloud/v3/TariffAssessmentSales. Can Retry: true. Url: https://0fd459cc-a2a5-41b4-9037-ef3115cbbbd8.az-eu.api.rabo.cloud/v3/TariffAssessmentSales. Can Retry: false"));
    }
}
