package dataunity.server.base.dto;

import dataunity.core.entity.RelSubjectColumns;
import dataunity.core.entity.RelVariableSubject;
import dataunity.core.entity.Variable;
import dataunity.core.entity.View;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.beans.BeanUtils;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class ViewDetailDTO extends View {

    private List<RelSubjectColumns> relSubjectColumns;

    private List<Variable> variables;

    private List<RelVariableSubject> relVariableSubjects;

    public ViewDetailDTO(View view) {
        BeanUtils.copyProperties(view, this);
    }
}
