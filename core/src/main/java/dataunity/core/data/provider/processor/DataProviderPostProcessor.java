package dataunity.core.data.provider.processor;

import dataunity.core.base.processor.ExtendProcessor;
import dataunity.core.base.processor.ProcessorResponse;
import dataunity.core.data.provider.DataProviderSource;
import dataunity.core.data.provider.Dataframe;
import dataunity.core.data.provider.ExecuteParam;
import dataunity.core.data.provider.QueryScript;

public interface DataProviderPostProcessor extends ExtendProcessor {

    ProcessorResponse postRun(Dataframe frame, DataProviderSource config, QueryScript script,
        ExecuteParam executeParam);
}
