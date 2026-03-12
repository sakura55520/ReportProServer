package dataunity.data.provider;

import dataunity.core.data.provider.Column;
import dataunity.core.data.provider.Dataframe;
import org.apache.http.HttpResponse;

import java.io.IOException;
import java.util.List;

public interface HttpResponseParser {

    Dataframe parseResponse(String targetPropertyName, HttpResponse response, List<Column> columns)
        throws IOException;

}
