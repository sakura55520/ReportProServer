package dataunity.core.data.provider.processor;

import dataunity.core.base.processor.ExtendProcessor;
import dataunity.core.base.processor.ProcessorResponse;
import dataunity.core.data.provider.DataProviderSource;
import dataunity.core.data.provider.ExecuteParam;
import dataunity.core.data.provider.QueryScript;

public interface DataProviderPreProcessor extends ExtendProcessor {

    ProcessorResponse preRun(DataProviderSource config, QueryScript script,
        ExecuteParam executeParam);
}
