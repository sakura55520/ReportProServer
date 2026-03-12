package dataunity.server.base.dto;

import dataunity.core.entity.Storyboard;
import dataunity.core.entity.Storypage;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class StoryboardDetail extends Storyboard {

    List<Storypage> storypages;

    private boolean download;

}
